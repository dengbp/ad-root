package com.yr.net.handle;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import com.yr.net.http.HttpResponse;
import com.yr.net.monitor.HandleListener;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Body;
import com.yr.net.packet.Head;
import com.yr.net.packet.PacketType;
import com.yr.net.pojo.HttpSyncEvent;
import com.yr.net.queue.HttpReqQueue;
import com.yr.net.queue.QueueManager;
import com.yr.net.util.DateUtil;
import com.yr.net.util.SpringUtil;
import com.yr.net.util.UUIdGenerator;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.*;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/**
 * @author dengbp
 * @ClassName HttpServerRequestHandler
 * @Description http 处理器
 * @date 2019-11-12 16:27
 */
@Slf4j
public class HttpRequestHandler  extends SimpleChannelInboundHandler<FullHttpRequest> implements ObserverAble {

    private final List<HandleListener> listeners = new Vector<>();
    private final ExecutorService executor;
    private final String uri;
    private static String CONTENT_TYPE = "text/json;charset=UTF-8";


    @Override
    public void channelReadComplete(ChannelHandlerContext ctx) {
        ctx.flush();
    }

    public HttpRequestHandler(String uri){
        this.uri = uri;
         executor = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors()+1, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<Runnable>(),new ThreadPoolExecutor.DiscardOldestPolicy());
        new Thread(() -> consumer(executor,QueueManager.QueueType.HTTP_QUEUE)).start();
    }

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, FullHttpRequest req) throws Exception {
        String responseData = "";
        String reqUri = req.uri();
        if(!uri.equalsIgnoreCase(uri)){
            responseData = "illegal request："+reqUri;
            response(com.yr.net.http.HttpResponse.fail().setMsg(responseData),ctx,CONTENT_TYPE, HttpResponseStatus.BAD_REQUEST);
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
            packet.setBody(body);
            HttpReqQueue queue = (HttpReqQueue)QueueManager.getQueue(QueueManager.QueueType.HTTP_QUEUE);
            queue.offer(packet);
            JSONArray macAdd = payload.getJSONArray("macAdd");
            String mac = macAdd.get(0).toString();
            DeviceInfo deviceInfo = this.getDeviceInfo(mac);
            if (deviceInfo == null){
                HttpResponse response = com.yr.net.http.HttpResponse.fail().setMsg("设备不存在或不在线");
                response(response,ctx,CONTENT_TYPE, HttpResponseStatus.METHOD_NOT_ALLOWED);
                return;
            }
            if (PacketType.download.getCode().equals(head.getType()) || PacketType.obtainCaptureScreen.getCode().equals(head.getType())){
                log.info("文件下载、logo更新、截屏上传指令结果请查表,type={}",head.getType());
                response(com.yr.net.http.HttpResponse.success().setMsg("文件下载、logo更新、截屏上传指令结果请查表"),ctx,CONTENT_TYPE, HttpResponseStatus.OK);
                return;
            }


            Thread thread = Thread.currentThread();
            log.info("放入线程keyId={}",thread.getId());
            HttpServerInitializer.threadLocal().put(new Long(thread.getId()),HttpResponse.fail().setFlag(false));
            HttpSyncEvent event = new HttpSyncEvent(null,thread);
            String key = deviceInfo.getId().toString().concat("-").concat(head.getType());
            log.info("放入http下发指令key={}",key);
            HttpServerInitializer.cache().put(key,event);
            LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(60));
            HttpResponse response = HttpServerInitializer.threadLocal().remove(new Long(thread.getId()));
            if (response.isFlag()){
                log.info("设备响应http指令，指令key={}",key);
                response(response,ctx,CONTENT_TYPE, HttpResponseStatus.OK);
            }else{
                log.info("设备超时响应http指令，指令key={}",key);
                response(response.setCode(HttpResponseStatus.GATEWAY_TIMEOUT.toString()).setMsg("设备响应超时"),ctx,CONTENT_TYPE, HttpResponseStatus.OK);
            }
        }else{
            responseData = "only support post request："+uri;
            response(com.yr.net.http.HttpResponse.fail().setMsg(responseData),ctx,CONTENT_TYPE, HttpResponseStatus.METHOD_NOT_ALLOWED);
            return;
        }
    }

    private DeviceInfo getDeviceInfo(String mac){
        DeviceInfoCriteria deviceInfoCriteria = new DeviceInfoCriteria();
        DeviceInfoCriteria.Criteria criteria = deviceInfoCriteria.createCriteria();
        criteria.andMacAddEqualTo(mac);
        criteria.andOnlineStatusEqualTo(new Byte("2"));
        DeviceInfoMapper mapper = SpringUtil.getBean(DeviceInfoMapper.class);
        List<DeviceInfo> list = mapper.selectByExample(deviceInfoCriteria);
        if (!list.isEmpty()){
            return list.get(0);
        }
        return null;
    }


    public static void response(HttpResponse resp,Object ctx, String contentType,
                          HttpResponseStatus status){
        String result = JSONObject.toJSONString(resp);
        log.info("http响应内容:{}",result);
        FullHttpResponse response = new DefaultFullHttpResponse(
                HttpVersion.HTTP_1_1,
                status,
                Unpooled.copiedBuffer(result, CharsetUtil.UTF_8));
        response.headers().set(HttpHeaderNames.CONTENT_TYPE, contentType);
        ((ChannelHandlerContext)ctx).writeAndFlush(response).addListener(ChannelFutureListener.CLOSE);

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
