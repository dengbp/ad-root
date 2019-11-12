package com.yr.net.handle;

import com.yr.net.analysis.HttpAnalysis;
import com.yr.net.packet.Body;
import com.yr.net.queue.HttpReqQueue;
import com.yr.net.queue.Queue;
import com.yr.net.queue.QueueManager;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.*;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.Map;
/**
 * @author dengbp
 * @ClassName HttpServerRequestHandler
 * @Description TODO
 * @date 2019-11-12 16:27
 */
@Slf4j
public class HttpRequestHandler  extends SimpleChannelInboundHandler<FullHttpRequest> {

    @Override
    public void channelReadComplete(ChannelHandlerContext ctx) {
        ctx.flush();
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, FullHttpRequest req) throws Exception {
        String responseData = "";
        String uri = req.uri();
        if(!"/index".equalsIgnoreCase(uri)){
            responseData = "illegal request："+uri;
            response(responseData,ctx,"text/json;charset=UTF-8", HttpResponseStatus.BAD_REQUEST);
            return;
        }
        Map<String,String> resMap = new HashMap<>();
        String method = req.method().name();
        resMap.put("method",req.method().name());
        resMap.put("uri",uri);
        ByteBuf body = req.content();
        byte[] reqByte = new byte[body.readableBytes()];
        body.readBytes(reqByte);
        String message = new String(reqByte, "UTF-8");
        log.info("request content:{}",message);

       /* if(HttpMethod.GET.equals(method)){

        }*/

        if(HttpMethod.POST.name().equals(method)){
            HttpReqQueue queue = (HttpReqQueue)QueueManager.getQueue(QueueManager.QueueType.HTTP_QUEUE);
            queue.offer(new Body(message));
            response("{ok:200}",ctx,"text/json;charset=UTF-8", HttpResponseStatus.OK);
        }else{
            responseData = "only support post request："+uri;
            response(responseData,ctx,"text/json;charset=UTF-8", HttpResponseStatus.METHOD_NOT_ALLOWED);
            return;
        }
    }

    private void response(String content, ChannelHandlerContext ctx,String contentType,
                          HttpResponseStatus status){
        FullHttpResponse response = new DefaultFullHttpResponse(
                HttpVersion.HTTP_1_1,
                HttpResponseStatus.OK,
                Unpooled.copiedBuffer(content, CharsetUtil.UTF_8));
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, contentType);
        ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);

    }
    static {
        new Thread(() -> HttpAnalysis.analysisHttp()).start();
    }
}
