package com.yr.net.authority;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.filter.*;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.PacketType;
import com.yr.net.session.*;
import io.netty.channel.Channel;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Map;

/**
 * @author dengbp
 * @ClassName DeviceConnectAuth
 * @Description 认证
 * @date 2019/2/25 12:30 AM
 */
@Slf4j
public class DeviceConnectAuth extends AbstractConnectAuth {
    public static DeviceConnectAuth getInstance = new DeviceConnectAuth();

    private DeviceConnectAuth(){

    }
    @Override
    public boolean auth(io.netty.channel.Channel channel, Object msg) {
        /** 判断是否已在sessionFactory容器里有该连接对应的session */
        if (isAuthored(channel.id().asLongText())) {
            SessionFactory.sink(channel, (AbstractPacket) msg);
            return true;
        }
        AbstractPacket packet = (AbstractPacket) msg;
        if (PacketType.auth.getCode().equals(packet.getHead().getType())){
            log.info("设备连接安全认证,认证报文={}", JSONObject.toJSONString(packet));
            Map mapType = (Map)packet.getBody().getPayload();
            return this.process(channel,packet,mapType.get("device").toString());
        }
        return false;
    }

    private boolean process(Channel channel,AbstractPacket packet,String macAddr){
        com.yr.net.ad.model.DeviceInfo temp = new com.yr.net.ad.model.DeviceInfo();
        /** 判断该设备是否在数据库中存在 */
        if (authorization(channel.id().asLongText(), macAddr,TerminalType.DEVICE,temp)) {
            packet.getHead().setSessionID(temp.getId());
            AbstractIoSession session = this.initSession(channel,temp.getId());
            if (session == null){
                return false;
            }
            SessionFactory.sink(channel,packet);
            log.info("设备连接绑定成功,设备mac={}...",macAddr);
            return true;
        } else {
            channel.close();
            log.warn("设备连接绑定失败,没有该设备id={}...",macAddr);
            return false;
        }
    }

    @Override
    protected AbstractIoSession initSession(Channel channel, Long sessionId) {
        AbstractIoSession session = SessionFactory.createSession(SessionType.Device,channel);
        if (session==null){
            channel.close();
            return null;
        }
        AttributeMap attributeMap = SessionFactory.getAttributeMap();
        Attribute attribute = attributeMap.attr(AttributeKey.valueOf(sessionId.toString()));
        if (attribute.get()!=null){
            log.info("旧的绑定channelId={}",channel.id().asLongText());
            //attribute.remove();
            attribute.set(null);
        }
        attribute.setIfAbsent(channel.id().asLongText());

        Attribute test = SessionFactory.getAttributeMap().attr(AttributeKey.valueOf(sessionId.toString()));
        Object channelId = test.get();

        log.info("session id 绑定成功：sessionId={},channelId={}",sessionId,channelId);
        session.setId(sessionId);
        session.setConnected(true);
        session.setClosing(false);
        session.setAttributeMap(new DefaultIoSessionAttributeMap());
        session.setAttribute("connectTime",new Date());
        session.getFilterChain()
                /* 每个业务类型一个filter **/
                .addLast("SessionAttributeInitializingFilter",new SessionAttributeInitializingFilter())
                .addLast("ParseMessageFilter",new DeviceLoginFilter())
                .addLast("HeartBeatFilter",new HeartBeatFilter())
                .addLast("DownloadFilter",new DownloadFilter())
                .addLast("SetPlayListFilter",new SetPlayListFilter())
                .addLast("ScreenshotListFilter",new ScreenshotListFilter())
                .addLast("WifiFilter",new WifiFilter())
                .addLast("KeepAliveFilter",new KeepAliveFilter())
                .addLast("ExchangeFilter",new ExchangeFilter())
                .addLast("SendFilter",new DeviceSendFilter())
                .addLast("CloseSessionFilter",new CloseSessionFilter());
        session.setConfig(new AbstractIoSessionConfig() {
            @Override
            protected void doSetAll(IoSessionConfig config) {

            }
        });
        return session;
    }


}
