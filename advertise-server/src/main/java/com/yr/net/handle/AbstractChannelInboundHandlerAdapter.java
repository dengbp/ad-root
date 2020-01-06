package com.yr.net.handle;

import com.yr.net.monitor.HandleListener;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.session.SessionFactory;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Vector;

/**
 * @author dengbp
 * @ClassName AbstractChannelInboundHandlerAdapter
 * @Description TODO
 * @date 2019/4/22 10:52 AM
 */
@Slf4j
public abstract class AbstractChannelInboundHandlerAdapter extends ChannelInboundHandlerAdapter implements ObserverAble{
    private final List<HandleListener> listeners = new Vector<>();
    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof IdleStateEvent) {
            IdleStateEvent event = (IdleStateEvent) evt;
            if (event.state() == IdleState.READER_IDLE) {
                long sessionId = SessionFactory.get(ctx.channel().id().asLongText())==null?-1:SessionFactory.get(ctx.channel().id().asLongText()).getId();
                log.warn("关闭设备不活跃通道,session id={}",sessionId);
                SessionFactory.cleanSessionByCid(ctx);
            }
        } else {
            super.userEventTriggered(ctx,evt);
        }
    }

    @Override
    public ObserverAble register(HandleListener listener) {
        listeners.add(listener);
        return this;
    }

    @Override
    public void unRegister(HandleListener listener) {
        listeners.remove(listener);
    }

    @Override
    public void notifyObserver(AbstractPacket packet) {
        listeners.forEach(listener -> {
            listener.listen(packet);
        });
    }
}
