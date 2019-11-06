package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ErrorCode;
import com.yr.net.packet.PacketType;
import com.yr.net.packet.SendPacket;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.IoSession;
import com.yr.net.session.SessionFactory;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import lombok.extern.slf4j.Slf4j;

import java.util.Locale;


/**
 * @author dengbp
 * @ClassName ParseMessageFilter
 * @Description 解析报文过滤器
 * @date 2019/2/20 2:32 PM
 */
@Slf4j
public class AppParseMessageFilter extends IoFilterAdapter {

    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method...");
        nextFilter.sessionClosed(session);
    }


    @Override
    public void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception {
        log.error(cause.getMessage());
        cause.printStackTrace();
        nextFilter.exceptionCaught(session,cause);
    }

    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        switch (PacketType.getTypeByCode(packet.getHead().getType())){
            case heartBeat :
                log.info("received heart-beat from client:{}", JSONObject.toJSON(packet));
                break;
            case commandReq:
                if (!session.isClosing()){
                    nextFilter.exchange(session,packet);
                }
                break;
            case gpsReqB:
                session.setAttribute(IoSession.REQ_TYPE,packet.getHead().getType());
                subscribe(packet);
                break;
            case gpsReqBE:
                this.addAttribute(session,IoSession.REQ_TYPE,packet.getHead().getType());
                unSubscribe(packet);
                break;
            default :
                log.warn("认证成功后只处理指令和跳的数据包:{}",packet);
                SendPacket sendPacket = (SendPacket)AbstractPacket.createFailPacket(packet.getHead().getPacketId(), ErrorCode.packet_type_error);
                nextFilter.messageSent(session,sendPacket);
        }
    }

    private void subscribe(AbstractPacket packet){
        AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
        Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(packet.getHead().getTo()));
        Object channelId = attribute.get();
        if (channelId == null) {
            log.warn("订阅设备不存在，id[{}]",packet.getHead().getTo());
            return;
        }
        AbstractIoSession targetSession = SessionFactory.get((String)channelId);
        if (targetSession == null || !targetSession.getChannel().isActive()){
            log.warn("订阅设备已断开，id[{}]",packet.getHead().getTo());
            return;
        }
        targetSession.subscribe(packet.getHead().getId());
    }

    private void unSubscribe(AbstractPacket packet){
        AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
        Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(packet.getHead().getTo()));
        Object channelId = attribute.get();
        if (channelId == null) {
            log.warn("取消订阅设备不存在，id[{}]",packet.getHead().getTo());
            return;
        }
        AbstractIoSession targetSession = SessionFactory.get((String)channelId);
        if (targetSession != null){
            targetSession.unSubscribe(packet.getHead().getId());
        }
    }

    private void addAttribute(IoSession session,String key,Object value){
        session.setAttribute(key,value);
    }

    @Override
    public void messageSent(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        log.info("call messageSent[{}] method ...",packet.getBody().getPayload());
        nextFilter.messageSent(session,packet);
    }

    @Override
    public void filterClose(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call filterClose method...");
        nextFilter.filterClose(session);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
