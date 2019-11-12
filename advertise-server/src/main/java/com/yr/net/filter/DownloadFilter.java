package com.yr.net.filter;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.*;
import com.yr.net.queue.HttpReqQueue;
import com.yr.net.queue.Queue;
import com.yr.net.queue.QueueManager;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.IoSession;
import com.yr.net.session.SessionFactory;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.TimeUnit;

@Slf4j
public class DownloadFilter extends IoFilterAdapter {

    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method... DownloadFilter");
        nextFilter.sessionClosed(session);
    }

    @Override
    public void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception {
        cause.printStackTrace();
        log.error(cause.getMessage());
        nextFilter.exceptionCaught(session,cause);
    }

    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        if(PacketType.downloadRes == PacketType.getTypeByCode(packet.getHead().getType())){
            log.info("下载文件成功响应:{}",JSONObject.toJSONString(packet));
        }
        nextFilter.messageReceived(session, packet);
    }
}
