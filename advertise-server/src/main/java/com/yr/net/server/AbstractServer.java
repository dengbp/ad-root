package com.yr.net.server;

import com.yr.net.handle.DeviceServerInHandler;
import com.yr.net.handle.DeviceServerOutHandler;
import com.yr.net.monitor.ClickTotalListener;
import com.yr.net.monitor.TcpCommandListener;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.handler.codec.DelimiterBasedFrameDecoder;
import io.netty.handler.codec.LineBasedFrameDecoder;
import io.netty.handler.codec.string.StringDecoder;
import io.netty.handler.logging.LogLevel;
import io.netty.handler.logging.LoggingHandler;
import io.netty.handler.timeout.IdleStateHandler;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author dengbp
 * @ClassName AbstractServer
 * @Description 服务抽象类
 * @date 2019/1/12 10:33 AM
 */
@Slf4j
public abstract class AbstractServer {
    protected final int port;
    private static final int TIME_OUT = 60 * 1;
    private static final int SO_BACKLOG = 128;
    private static final String PACKAGE_END="$_$";

    protected AbstractServer(int port) {
        this.port = port;
    }

    public void start() {
        EventLoopGroup parentGroup = new NioEventLoopGroup();
        EventLoopGroup childGroup = new NioEventLoopGroup();
        try {
            ServerBootstrap b = new ServerBootstrap();
            b.group(parentGroup, childGroup)
                    .channel(NioServerSocketChannel.class)
                    .childHandler(new ChannelInitializer<SocketChannel>() {
                        @Override
                        public void initChannel(SocketChannel ch) throws Exception {
                            ByteBuf delimiter = Unpooled.copiedBuffer(PACKAGE_END.getBytes());
                            DeviceServerInHandler deviceServerInHandler = new DeviceServerInHandler("DeviceServerInHandler");
                            ch.pipeline().addLast(new DelimiterBasedFrameDecoder(1345514, delimiter))//new LineBasedFrameDecoder(1345514))
                                    //.addLast(new StringDecoder())
                                    .addLast(new IdleStateHandler(TIME_OUT, 5*60, 5*60, TimeUnit.SECONDS))
                                    .addLast(deviceServerInHandler,new LoggingHandler(LogLevel.INFO))
                                    .addLast(new DeviceServerOutHandler("DeviceServerOutHandler"),new LoggingHandler(LogLevel.INFO))
                                     ;
                            deviceServerInHandler.register(new TcpCommandListener());
                            deviceServerInHandler.register(new ClickTotalListener());
                        }
                    })
                    /**设置tcp缓冲区 */
                    .option(ChannelOption.SO_BACKLOG, 2*1024)
                    /** 设置接收缓冲大小 */
                    .option(ChannelOption.SO_RCVBUF, 32*1024);
                    /** 保持连接 */
                    //.option(ChannelOption.SO_KEEPALIVE, true);
            log.info("TCP服务启动成功：监听端口：{}", port);
            // Bind and start to accept incoming connections.
            ChannelFuture f = b.bind(port).sync();

            // Wait until the server socket is closed.
            // In this example, this does not happen, but you can do that to gracefully
            // shut down your server.
            f.channel().closeFuture().sync();
        } catch (InterruptedException e) {
            log.error(e.getMessage());
        } finally {
            childGroup.shutdownGracefully();
            parentGroup.shutdownGracefully();
        }
    }
}
