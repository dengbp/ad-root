package com.yr.net.handle;

import com.yr.net.monitor.BeanServer;
import com.yr.net.session.SessionFactory;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import lombok.extern.slf4j.Slf4j;

/**
 * @author dengbp
 * @ClassName AbstractChannelInboundHandlerAdapter
 * @Description TODO
 * @date 2019/4/22 10:52 AM
 */
@Slf4j
public class AbstractChannelInboundHandlerAdapter extends ChannelInboundHandlerAdapter {

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof IdleStateEvent) {
            IdleStateEvent event = (IdleStateEvent) evt;
            if (event.state() == IdleState.READER_IDLE) {
                long sessionId = SessionFactory.get(ctx.channel().id().asLongText())==null?-1:SessionFactory.get(ctx.channel().id().asLongText()).getId();
                log.warn("关闭设备不活跃通道,session id={}",sessionId);
                SessionFactory.cleanSessionInfo(ctx);
            }
        } else {
            super.userEventTriggered(ctx,evt);
        }
    }
}
