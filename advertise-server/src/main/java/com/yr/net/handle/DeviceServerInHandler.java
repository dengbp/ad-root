package com.yr.net.handle;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.authority.DeviceConnectAuth;
import com.yr.net.monitor.BeanServer;
import com.yr.net.packet.*;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.SessionFactory;
import com.yr.net.util.UUIdGenerator;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.util.AttributeKey;
import io.netty.util.CharsetUtil;
import io.netty.util.ReferenceCountUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * The type Device server handler.
 *
 * @author dengbp
 * @ClassName DeviceServerHandler
 * @Description 实现接收服务
 * @date 2018 /12/24 上午10:06
 */
@Slf4j
public class DeviceServerInHandler extends AbstractChannelInboundHandlerAdapter {

    private final String name;

    public DeviceServerInHandler(String name) {
        this.name = name;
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
            packet = JSONObject.parseObject((String)message,ReceivePacket.class);
            auth = DeviceConnectAuth.getInstance.auth(ctx.channel(),packet);
            if(!auth){
                packet.getHead().setSessionID("1001");
                packet.getHead().setStatusCode(ErrorCode.auth_unregistered_error.getCode());
                packet.getBody().setPayload("");
                String authResp = JSONObject.toJSONString(packet);
                ctx.channel().writeAndFlush(Unpooled.copiedBuffer(authResp, CharsetUtil.UTF_8));
                log.info("认证失败响应:{}",authResp);
            }
        }catch (Exception e){
            e.printStackTrace();
            log.error("数据包转换异常：{}",e.getMessage());
        } finally {
            ReferenceCountUtil.release(msg);
            if (!auth && packet != null){
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                ctx.channel().close();
                ctx.close();
            }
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

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        super.channelInactive(ctx);
        SessionFactory.cleanSessionInfo(ctx);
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