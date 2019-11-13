package com.yr.net.handle;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.monitor.HttpHandleListener;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Body;
import com.yr.net.packet.Head;
import com.yr.net.queue.HttpReqQueue;
import com.yr.net.queue.Queue;
import com.yr.net.queue.QueueManager;
import com.yr.net.util.DateUtil;
import com.yr.net.util.UUIdGenerator;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.*;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author dengbp
 * @ClassName HttpServerRequestHandler
 * @Description http 处理器
 * @date 2019-11-12 16:27
 */
@Slf4j
public class HttpRequestHandler  extends SimpleChannelInboundHandler<FullHttpRequest> implements ObserverAble {
    private final List<HttpHandleListener> listeners = new Vector<>();
    private final ExecutorService executor;
    /* /index **/
    private final String uri;

    @Override
    public void channelReadComplete(ChannelHandlerContext ctx) {
        ctx.flush();
    }

    public HttpRequestHandler(String uri){
        this.uri = uri;
         executor = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors()+1, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<Runnable>(),new ThreadPoolExecutor.DiscardOldestPolicy());
        new Thread(() -> consumer()).start();
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, FullHttpRequest req) throws Exception {
        String responseData = "";
        String reqUri = req.uri();
        if(!uri.equalsIgnoreCase(uri)){
            responseData = "illegal request："+reqUri;
            response(com.yr.net.http.HttpResponse.fail().setMsg(responseData),ctx,"text/json;charset=UTF-8", HttpResponseStatus.BAD_REQUEST);
            return;
        }
        Map<String,String> resMap = new HashMap<>();
        String method = req.method().name();
        resMap.put("method",req.method().name());
        resMap.put("uri",reqUri);
        ByteBuf reqBody = req.content();
        byte[] reqByte = new byte[reqBody.readableBytes()];
        reqBody.readBytes(reqByte);
        String message = new String(reqByte, "UTF-8");
        log.info("post request content:{}",message);
        if(HttpMethod.POST.name().equals(method)){
            JSONObject payload = JSONObject.parseObject(message);
            Head head = new Head();
            head.setPacketId(UUIdGenerator.getId());
            head.setSeq(UUIdGenerator.getId());
            head.setTime(DateUtil.getCurrentDateTimeToLong());
            head.setType(payload.getString("type"));
            AbstractPacket packet = new AbstractPacket();
            packet.setHead(head);
            Body body = new Body();
            body.setPayload(payload);
            HttpReqQueue queue = (HttpReqQueue)QueueManager.getQueue(QueueManager.QueueType.HTTP_QUEUE);
            queue.offer(packet);
            response(com.yr.net.http.HttpResponse.success(),ctx,"text/json;charset=UTF-8", HttpResponseStatus.OK);
        }else{
            responseData = "only support post request："+uri;
            response(com.yr.net.http.HttpResponse.fail().setMsg(responseData),ctx,"text/json;charset=UTF-8", HttpResponseStatus.METHOD_NOT_ALLOWED);
            return;
        }
    }

    private void consumer(){
        Queue queue = QueueManager.getQueue(QueueManager.QueueType.HTTP_QUEUE);
        for ( ;; ){
            AbstractPacket packet = (AbstractPacket) queue.poll();
            if(packet == null){
                log.info("queue is empty...");
                try {
                    Thread.sleep(3000);
                    continue;
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            executor.execute(()->notifyObserver(packet));
        }
    }

    private void response(com.yr.net.http.HttpResponse resp, ChannelHandlerContext ctx,String contentType,
                          HttpResponseStatus status){
        FullHttpResponse response = new DefaultFullHttpResponse(
                HttpVersion.HTTP_1_1,
                status,
                Unpooled.copiedBuffer(JSONObject.toJSONString(resp), CharsetUtil.UTF_8));
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, contentType);
        ctx.writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);

    }

    @Override
    public void register(HttpHandleListener listener) {
        listeners.add(listener);
    }

    @Override
    public void unRegister(HttpHandleListener listener) {
        listeners.remove(listener);
    }

    @Override
    public void notifyObserver(AbstractPacket packet) {
        listeners.forEach(listener -> {
            listener.listen(packet);
        });
    }
}
