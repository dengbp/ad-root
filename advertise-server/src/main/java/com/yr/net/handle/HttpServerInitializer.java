package com.yr.net.handle;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;

/**
 * @author dengbp
 * @ClassName HttpServerInitializer
 * @Description TODO
 * @date 2019-11-12 16:46
 */
public class HttpServerInitializer extends ChannelInitializer<SocketChannel> {

    @Override
    protected void initChannel(SocketChannel channel) throws Exception {
        ChannelPipeline pipeline = channel.pipeline();
        /* http 编解码 **/
        pipeline.addLast(new HttpServerCodec());
        /* http 消息聚合器  512*1024为接收的最大contentLength **/
        pipeline.addLast("httpAggregator",new HttpObjectAggregator(512*1024));
        /* 请求处理器 **/
        pipeline.addLast(new HttpRequestHandler());

    }
}
