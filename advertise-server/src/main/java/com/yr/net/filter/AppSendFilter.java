package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.session.IoSession;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import lombok.extern.slf4j.Slf4j;

import java.util.Locale;

/**
 * @author dengbp
 * @ClassName SendFilter
 * @Description 发送过滤器
 * @date 2019/2/20 2:33 PM
 */
@Slf4j
public class AppSendFilter extends IoFilterAdapter {

    @Override
    public void messageSent(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        String message = JSONObject.toJSONString(packet);
        log.info("服务器直接发送内容：{}",message);
        session.getChannel().writeAndFlush(new TextWebSocketFrame(message));
        //nextFilter.messageSent(session,packet);
    }
}
