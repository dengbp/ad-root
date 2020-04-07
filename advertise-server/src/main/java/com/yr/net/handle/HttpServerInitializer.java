package com.yr.net.handle;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.yr.net.http.HttpResponse;
import com.yr.net.monitor.HttpCommandListener;
import com.yr.net.pojo.HttpSyncEvent;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * @author dengbp
 * @ClassName HttpServerInitializer
 * @Description TODO
 * @date 2019-11-12 16:46
 */
public class HttpServerInitializer extends ChannelInitializer<SocketChannel> {
    private final String uri;
    private static Cache<String, HttpSyncEvent> cache;
    private static final Map<Thread, HttpResponse> threadLocal = new ConcurrentHashMap<>();

    static{
        cache = CacheBuilder.newBuilder()
                .maximumSize(500)
                .expireAfterAccess(60, TimeUnit.SECONDS)
                //.weakValues()
                .build();
    }

    public static Cache<String,HttpSyncEvent> cache(){
        return cache;
    }

    public static Map<Thread, HttpResponse> threadLocal(){
        return threadLocal;
    }

    public HttpServerInitializer(String uri) {
        this.uri = uri;
    }

    @Override
    protected void initChannel(SocketChannel channel) throws Exception {
        ChannelPipeline pipeline = channel.pipeline();
        /* http 编解码 **/
        pipeline.addLast(new HttpServerCodec());
        /* http 消息聚合器  512*1024为接收的最大contentLength **/
        pipeline.addLast("httpAggregator",new HttpObjectAggregator(512*1024));
        /* 请求处理器 **/
        HttpRequestHandler httpRequestHandler = new HttpRequestHandler(uri);
        httpRequestHandler.register(new HttpCommandListener());

        pipeline.addLast(httpRequestHandler);

    }
}
