package com.yr.net.handle;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.authority.DeviceConnectAuth;
import com.yr.net.http.HttpResponse;
import com.yr.net.monitor.BeanServer;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ErrorCode;
import com.yr.net.packet.ReceivePacket;
import com.yr.net.pojo.HttpSyncEvent;
import com.yr.net.queue.QueueManager;
import com.yr.net.queue.TcpCommandQueue;
import com.yr.net.session.SessionFactory;
import com.yr.net.util.SpringUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCountUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/**
 * The type Device server handler.
 *
 * @author dengbp
 * @ClassName DeviceServerHandler
 * @Description 实现接收服务
 * @date 2018 /12/24 上午10:06
 */
@Slf4j
public class DeviceServerInHandler extends AbstractChannelInboundHandlerAdapter{
    private final String name;
    private final ExecutorService executor;
    private static final String PACKAGE_END="$_$";

    public DeviceServerInHandler(String name) {
        this.name = name;
        executor = new ThreadPoolExecutor(Runtime.getRuntime().availableProcessors(), Runtime.getRuntime().availableProcessors()+1, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<Runnable>(),new ThreadPoolExecutor.DiscardOldestPolicy());
        new Thread(() -> consumer(executor,QueueManager.QueueType.TCP_COMMAND_QUEUE)).start();
    }

    @Override
    public void channelRegistered(ChannelHandlerContext ctx) throws Exception {
        super.channelRegistered(ctx);
        BeanServer.getDeviceConnectNum().incrementAndGet();
    }

    /**
     * Description 被调后于handlerRemoved方法
     * @Author dengbp
     * @Date 3:46 PM 2019/5/4
     * @param ctx ctx
     * @return void
     **/
    @Override
    public void channelUnregistered(ChannelHandlerContext ctx) throws Exception {
        super.channelUnregistered(ctx);
        BeanServer.getDeviceConnectNum().decrementAndGet();
    }

    /**
     * 接收到SOCKET的时候会调用此方法
     *
     * @param ctx
     * @param msg
     * @throws Exception
     */
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg){
        boolean auth = true;
        AbstractPacket packet = null;
        try{
            ByteBuf bb = (ByteBuf)msg;
            byte[] reqByte = new byte[bb.readableBytes()];
            bb.readBytes(reqByte);
            String message = new String(reqByte, "UTF-8");
            log.info("receive message:{}",message);
            packet = JSONObject.parseObject(message,ReceivePacket.class);
            auth = DeviceConnectAuth.getInstance.auth(ctx.channel(),packet);
            if(!auth){
                packet.getHead().setStatusCode(ErrorCode.auth_unregistered_error.getCode());
                packet.getBody().setPayload(null);
                String authResp = JSONObject.toJSONString(packet);
                ctx.channel().writeAndFlush(Unpooled.copiedBuffer(authResp.concat(PACKAGE_END), CharsetUtil.UTF_8));
                log.info("认证失败响应:{}",authResp);
            }
            this.sinkToHttp(packet.getHead().getSessionID(),packet.getHead().getType(),packet.getHead().getStatusCode());
            TcpCommandQueue queue = (TcpCommandQueue) QueueManager.getQueue(QueueManager.QueueType.TCP_COMMAND_QUEUE);
            queue.offer(packet);
        }catch (Exception e){
            e.printStackTrace();
            log.error("数据包转换异常：{}",e.getMessage());
        } finally {
            ReferenceCountUtil.release(msg);
            if (!auth && packet != null){
                try {
                    Thread.sleep(30000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                ctx.channel().close();
                ctx.close();
            }
        }
    }

    /**
     * Description 可以放到转换器里去做
     * @param sessionID
     * @param type
     * @param status
     * @return void
     * @Author dengbp
     * @Date 16:07 2020-04-07
     **/
    private synchronized void sinkToHttp(Long sessionID,String type,String status){
        String key = sessionID.toString().concat("-").concat(type);
        HttpSyncEvent event = HttpServerInitializer.cache().getIfPresent(key);
        HttpServerInitializer.cache().invalidate(key);
        if (event != null){
            log.info("查找线程keyId={}",event.getThread().getId());
            HttpResponse response = HttpServerInitializer.threadLocal().get(new Long(event.getThread().getId()));
            response.setCode(status);
            response.setFlag(true);
            LockSupport.unpark(event.getThread());

        }
    }



    /**
     * 有新的连接加入的时候
     *
     * @param ctx
     * @throws Exception
     */
    @Override
    public void handlerAdded(ChannelHandlerContext ctx) throws Exception {
        log.info("新增Channel ,ChannelId = " + ctx.channel().id());
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        super.channelActive(ctx);
    }

    /**
     * Description 有连接断开被移除的时候调用(先于handlerRemoved)
     * @param ctx
     * @return void
     * @Author dengbp
     * @Date 21:46 2019-12-30
     **/
    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        super.channelInactive(ctx);
        long sessionId = SessionFactory.get(ctx.channel().id().asLongText())==null?-1:SessionFactory.get(ctx.channel().id().asLongText()).getId();
        this.setOffLine(sessionId);
        SessionFactory.cleanSessionByCid(ctx);
    }

    /**
     * 有连接断开被移除的时候调用(先于channelUnregistered)
     *
     * @param ctx
     * @throws Exception
     */
    @Override
    public void handlerRemoved(ChannelHandlerContext ctx) throws Exception {
        log.info("移除Channel ,ChannelId = " + ctx.channel().id().asLongText());
        SessionFactory.remove(ctx.channel().id().asLongText());
        ctx.close();


    }

    private void setOffLine(long sessionId){
        DeviceInfoMapper bean = SpringUtil.getBean(DeviceInfoMapper.class);
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setId(sessionId);
        deviceInfo.setOnlineStatus(new Byte("1"));
        bean.updateByPrimaryKeySelective(deviceInfo);
        log.info("设备id[{}]更新成离线状态",sessionId);
    }

    /**
     * 发生异常的时候调用
     *
     * @param ctx
     * @param cause
     * @throws Exception
     */
    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        log.error(cause.getMessage());
        SessionFactory.remove(ctx.channel().id().asLongText());
        ctx.close();
    }
}
