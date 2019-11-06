/*
 * Copyright 2012 The Netty Project
 *
 * The Netty Project licenses this file to you under the Apache License,
 * version 2.0 (the "License"); you may not use this file except in compliance
 * with the License. You may obtain a copy of the License at:
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
 * WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
 * License for the specific language governing permissions and limitations
 * under the License.
 */
package com.yr.net.handle;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.authority.AppConnectAuth;
import com.yr.net.monitor.BeanServer;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ReceivePacket;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.SessionFactory;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.handler.timeout.IdleState;
import io.netty.handler.timeout.IdleStateEvent;
import io.netty.util.AttributeKey;
import lombok.extern.slf4j.Slf4j;

import java.lang.management.ManagementFactory;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Description doto
 * @Author dengbp
 * @Date 7:43 PM 2019/2/18
 * @param 
 * @return 
 **/
@Slf4j
public class WebSocketFrameHandler extends SimpleChannelInboundHandler<TextWebSocketFrame> {

    @Override
    protected void channelRead0(ChannelHandlerContext channelHandlerContext, TextWebSocketFrame textWebSocketFrame){
        String content = textWebSocketFrame.text();
        log.info("接收到内容:{}",content);
        try{
            AbstractPacket packet = JSONObject.parseObject(content,ReceivePacket.class);
            AppConnectAuth.getInstance.auth(channelHandlerContext.channel(),packet);
        }catch (Exception e){
            e.printStackTrace();
            log.error("数据包转换异常：{}",e.getMessage());
        }
        /*finally {
            ReferenceCountUtil.release(textWebSocketFrame);
        }*/
    }

    @Override
    public void channelRegistered(ChannelHandlerContext ctx) throws Exception {
        super.channelRegistered(ctx);
        log.info("新增Channel ,ChannelId = " + ctx.channel().id());
        BeanServer.getAppConnectNum().incrementAndGet();
    }

    @Override
    public void channelUnregistered(ChannelHandlerContext ctx) throws Exception {
        super.channelUnregistered(ctx);
        log.info("移除Channel ,ChannelId = " + ctx.channel().id());
        BeanServer.getAppConnectNum().decrementAndGet();
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        super.channelActive(ctx);
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 7:04 PM 2019/2/18
     * @param ctx ctx
     * @return void
     **/
    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        super.channelInactive(ctx);
        SessionFactory.cleanSessionInfo(ctx);
    }

    @Override
    public void channelReadComplete(ChannelHandlerContext ctx) throws Exception {
        super.channelReadComplete(ctx);
    }

    @Override
    public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
        if (evt instanceof IdleStateEvent) {
            IdleStateEvent event = (IdleStateEvent) evt;
            if (event.state() == IdleState.READER_IDLE) {
                long sessionId = SessionFactory.get(ctx.channel().id().asLongText())==null?-1:SessionFactory.get(ctx.channel().id().asLongText()).getId();
                log.warn("关闭小程序不活跃通道,session id={}",sessionId);
                SessionFactory.cleanSessionInfo(ctx);
            }
        } else {
            super.userEventTriggered(ctx,evt);
        }
    }

    @Override
    public void channelWritabilityChanged(ChannelHandlerContext ctx) throws Exception {
        super.channelWritabilityChanged(ctx);
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        super.exceptionCaught(ctx, cause);
        SessionFactory.remove(ctx.channel().id().asLongText());
        ctx.close();
        log.error(cause.getMessage());
    }

}
