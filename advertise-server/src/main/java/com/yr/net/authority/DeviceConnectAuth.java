package com.yr.net.authority;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.device.codec.MsgDecoder;
import com.yr.net.entity.DeviceGpsLog;
import com.yr.net.filter.*;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.PacketType;
import com.yr.net.session.*;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang3.StringUtils;

import java.util.Date;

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
        log.info("设备连接安全认证,认证报文={}", JSONObject.toJSONString(packet));
        ByteBuf byteBuf = (ByteBuf) packet.getBody().getPayload();
        byte[] receiveMsgBytes = new byte[byteBuf.readableBytes()];
        byteBuf.readBytes(receiveMsgBytes);
        String msgStr = Hex.encodeHexString(receiveMsgBytes);
        String commandType = msgStr.substring(0, 2);
        if (StringUtils.equals(PacketType.gps.getCode(), commandType)) {
            try {
                DeviceGpsLog deviceGpsLog = MsgDecoder.getInstance().byte2PackageData(msgStr).convertLocationMsg();
                return this.process(channel,packet,Long.parseLong(deviceGpsLog.getDeviceId()));
            }catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } else {
            msgStr = org.apache.commons.codec.binary.StringUtils.newStringUtf8(receiveMsgBytes);
            String[] temp = msgStr.replace("(", "").replace(")", "").split(",");
            long sessionId = Long.parseLong(temp[0]);
            return this.process(channel,packet,sessionId);
        }
    }

    private boolean process(Channel channel,AbstractPacket packet,Long sessionId){
        /** 判断该设备是否在数据库中存在 */
        if (authorization(channel.id().asLongText(), sessionId,TerminalType.DEVICE)) {
            AbstractIoSession session = this.initSession(channel, sessionId);
            if (session == null){
                return false;
            }
            SessionFactory.sink(channel,packet);
            log.info("设备连接绑定成功,设备id={}...",sessionId);
            return true;
        } else {
            channel.close();
            log.warn("设备连接绑定失败,没有该设备id={}...",sessionId);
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
            attribute.remove();
        }
        attribute.setIfAbsent(channel.id().asLongText());
        log.info("session id 绑定成功：sessionId={},channelId={}",sessionId,channel.id().asLongText());
        session.setId(sessionId);
        session.setConnected(true);
        session.setClosing(false);
        session.setAttributeMap(new DefaultIoSessionAttributeMap());
        session.setAttribute("connectTime",new Date());
        session.getFilterChain()
                .addLast("SessionAttributeInitializingFilter",new SessionAttributeInitializingFilter())
                .addLast("ParseMessageFilter",new DeviceParseMessageFilter())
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
