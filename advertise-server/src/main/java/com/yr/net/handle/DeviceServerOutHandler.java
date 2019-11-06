package com.yr.net.handle;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import lombok.extern.slf4j.Slf4j;

import java.net.SocketAddress;

/**
 * @author dengbp
 * @ClassName DeviceServerOutHandler
 * @Description TODO
 * @date 2019/2/21 2:53 PM
 */
@Slf4j
public class DeviceServerOutHandler  extends ChannelOutboundHandlerAdapter {

    private String name;

    public DeviceServerOutHandler(String name) {
        this.name = name;
    }

    @Override
    public void bind(ChannelHandlerContext ctx, SocketAddress localAddress, ChannelPromise promise) throws Exception {
        super.bind(ctx,localAddress,promise);
        log.info("{} bind",name);
    }

    @Override
    public void connect(ChannelHandlerContext ctx, SocketAddress remoteAddress, SocketAddress localAddress, ChannelPromise promise) throws Exception {
        super.connect(ctx,remoteAddress,localAddress,promise);
        log.info("{} connect",name);
    }

    @Override
    public void disconnect(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
        super.disconnect(ctx,promise);
        log.info("{} disconnect",name);
    }

    @Override
    public void close(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
        super.close(ctx,promise);
        log.info("{} close",name);
    }

    @Override
    public void deregister(ChannelHandlerContext ctx, ChannelPromise promise) throws Exception {
        log.info("{} deregister",name);
    }

    @Override
    public void read(ChannelHandlerContext ctx) throws Exception {
        ctx.read();
        log.info("{} read",name);
    }

    @Override
    public void write(ChannelHandlerContext ctx, Object msg, ChannelPromise promise) throws Exception {
        super.write(ctx,msg,promise);
    }

    @Override
    public void flush(ChannelHandlerContext ctx) throws Exception {
        log.info("{} flush",name);
        ctx.flush();
    }
}
