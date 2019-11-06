package com.yr.net.authority;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.filter.*;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ErrorCode;
import com.yr.net.packet.PacketType;
import com.yr.net.packet.SendPacket;
import com.yr.net.session.*;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.util.Date;

import static com.yr.net.packet.PacketType.gps;

/**
 * @author dengbp
 * @ClassName AppConnectAuth
 * @Description 认证
 * @date 2019/2/25 12:30 AM
 */
@Slf4j
public class AppConnectAuth extends AbstractConnectAuth {
    public static AppConnectAuth getInstance = new AppConnectAuth();

    private AppConnectAuth(){

    }

    @Override
    public boolean auth(Channel channel, Object msg) {
        boolean auth = true;
        if (isAuthored(channel.id().asLongText())){
            SessionFactory.sink(channel,(AbstractPacket)msg);
            return true;
        }
        try {
            SendPacket sendPacket;
            AbstractPacket packet = (AbstractPacket)msg;
            log.info("app连接安全认证,认证报文={}",JSONObject.toJSONString(packet));
            if (!StringUtils.equals(packet.getHead().getType(), PacketType.auth.getCode())){
                sendPacket = (SendPacket)AbstractPacket.createFailPacket(packet.getHead().getPacketId(), ErrorCode.auth_packet_type_error);
                log.warn("app连接绑定失败，用户未认证，用户手机号={}...",packet.getHead().getFrom());
                channel.writeAndFlush(new TextWebSocketFrame(JSONObject.toJSONString(sendPacket)));
                return auth = false;
            }
            Long sessionId = packet.getHead().getId();
            if (authorization(channel.id().asLongText(),sessionId,TerminalType.USER)){
                AbstractIoSession session = this.initSession(channel,sessionId);
                if (session==null){
                    return false;
                }
                sendPacket = (SendPacket) AbstractPacket.createSuccessPacket(packet.getHead().getPacketId());
                log.info("app连接绑定成功，用户手机号={}...",packet.getHead().getFrom());
                auth = true;
            }else {
                sendPacket = (SendPacket)AbstractPacket.createFailPacket(packet.getHead().getPacketId(), ErrorCode.auth_unregistered_error);
                log.warn("app连接绑定失败，用户未注册，用户手机号={}...",packet.getHead().getFrom());
                auth = false;
            }
            if (sendPacket != null){
                channel.writeAndFlush(new TextWebSocketFrame(JSONObject.toJSONString(sendPacket)));
            }
            return auth;
        }finally {
            if (!auth){
                log.info("认证失败,连接关闭...");
                channel.close();
            }
        }
    }

    @Override
    protected AbstractIoSession initSession(Channel channel,Long sessionId) {
        AbstractIoSession session = SessionFactory.createSession(SessionType.WebChat,channel);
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
                .addLast("AppParseMessageFilter",new AppParseMessageFilter())
                .addLast("KeepAliveFilter",new KeepAliveFilter())
                .addLast("ExchangeFilter",new ExchangeFilter())
                .addLast("SendFilter",new AppSendFilter())
                .addLast("CloseSessionFilter",new CloseSessionFilter());
        session.setConfig(new AbstractIoSessionConfig() {
            @Override
            protected void doSetAll(IoSessionConfig config) {
            }
        });
        return session;
    }
}
