package com.yr.net.session;

import com.yr.net.Process.AppSessionOpProcessor;
import com.yr.net.Process.DeviceSessionOpProcessor;
import com.yr.net.handle.SessionHandlerAdapter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.util.DateUtil;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import io.netty.util.DefaultAttributeMap;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author dengbp
 * @ClassName SessionFactory
 * @Description session工厂
 * @date 2019/1/16 2:01 PM
 */
@Slf4j
public class SessionFactory {

    /** 终端session key:channelId value:session*/
    private static Map<String, AbstractIoSession> sessions = new ConcurrentHashMap<>();

    private static final DefaultAttributeMap sessionIdMapChannelId = new DefaultAttributeMap();;

    /**
     * Description 创建session
     * @Author dengbp
     * @Date 2:36 PM 2019/1/16
     * @param type type
     * @return com.yr.net.session.AbstractIoSession
     **/
    public static AbstractIoSession createSession(SessionType type, Channel channel){
        AbstractIoSession abstractIoSession;
        switch (type) {
            case Device:
                abstractIoSession = new DeviceSession(new SessionHandlerAdapter(),new DeviceSessionOpProcessor(),channel,new Long(DateUtil.getCurrentDateTimeToStr()));
                break;
            case WebChat:
                abstractIoSession = new AppSession(new SessionHandlerAdapter(),new AppSessionOpProcessor(),channel,new Long(DateUtil.getCurrentDateTimeToStr()));
                break;
                default:
                    abstractIoSession = null;
        }
        if (channel != null){
            sessions.put(channel.id().asLongText(),abstractIoSession);
        }
        return abstractIoSession;
    }

    public static AbstractIoSession sink(Channel channel, AbstractPacket message){
        AbstractIoSession session = SessionFactory.get(channel.id().asLongText());
        if (session != null){
            session.getFilterChain().fireMessageReceived(message);
        }else {
            log.warn("session is null, discard message");
        }
        return session;
    }

    public static AbstractIoSession get(String key){
        return sessions.get(key);
    }

    public static AbstractIoSession remove(String key){
        return sessions.remove(key);
    }

    public static boolean containsKey(String key){
        return sessions.containsKey(key);
    }

    public static AttributeMap getAttributeMap(){
        return sessionIdMapChannelId;
    }

    public static void cleanSessionByCid(final ChannelHandlerContext ctx){
        AbstractIoSession session = SessionFactory.get(ctx.channel().id().asLongText());
        if (session==null){
            ctx.channel().close();
            return;
        }
        session.cleanSubscribers();
        Long sessionId = session==null?null:session.getId();
        if (sessionId != null){
            SessionFactory.getAttributeMap().attr(AttributeKey.valueOf(sessionId.toString())).remove();
        }
        SessionFactory.remove(ctx.channel().id().asLongText());
        ctx.channel().close();
        log.info("移除session id:{}",sessionId);
    }
}
