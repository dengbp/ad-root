package com.yr.net;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;

/**
 * The type Client handler.
 *
 * @author dengbp
 * @ClassName ClientHandler
 * @Description TODO
 * @date 2018 /12/25 下午12:45
 */
public class ClientHandler extends ChannelInboundHandlerAdapter {

    @Override
    public void channelActive(ChannelHandlerContext channelHandlerContext){
       // channelHandlerContext.writeAndFlush(Unpooled.copiedBuffer("(6081118888,2,S52,123)", CharsetUtil.UTF_8));
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable cause){
        cause.printStackTrace();
        channelHandlerContext.close();
    }

    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {

        try {
            ByteBuf bb = (ByteBuf)msg;
            byte[] respByte = new byte[bb.readableBytes()];
            bb.readBytes(respByte);
            String respStr = new String(respByte, "UTF-8");
            System.err.println("client--收到  ：" + respStr);

            String commond = Upload.screenshot();
            System.out.println("------:"+commond);
            ctx.channel().writeAndFlush(Unpooled.copiedBuffer(commond.getBytes("UTF-8")));

        } finally{
            // 必须释放msg数据
            ReferenceCountUtil.release(msg);

        }

    }
}
