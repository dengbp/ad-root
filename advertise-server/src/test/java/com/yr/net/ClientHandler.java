package com.yr.net;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;

import java.io.UnsupportedEncodingException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * The type Client handler.
 *
 * @author dengbp
 * @ClassName ClientHandler
 * @Description TODO
 * @date 2018 /12/25 下午12:45
 */
public class ClientHandler extends ChannelInboundHandlerAdapter {

    private static  ChannelHandlerContext ctx;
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

            ClientHandler.ctx = ctx;
            this.wifiSetting();
            Executors.newSingleThreadExecutor().execute(ClientHandler::sendHeartBeat);
//            String commond = Upload.screenshot();
//            System.out.println("------:"+commond);
//            ctx.channel().writeAndFlush(Unpooled.copiedBuffer(commond.getBytes("UTF-8")));

        } finally{
            // 必须释放msg数据
            ReferenceCountUtil.release(msg);

        }

    }

    private void wifiSetting(){
         String wifi = "{\"body\":{\"payload\":{\"wifiNameCanuseeOne\":\"\",\"wifiNameCanuseePasswordOne\":\"\",\"wifiNameCanuseePasswordTwo\":\"QAZ123wsx\",\"wifiNameCanuseeTwo\":\"lesliewifi8\",\"wifiNameUse\":\"\",\"wifiNameUsePassword\":\"\"}},\"head\":{\"appVersion\":\"1.3:48\",\"contentCode\":\"UTF-8\",\"length\":0,\"packetId\":\"201912162226551\",\"packetSize\":0,\"seq\":1,\"sessionID\":\"3\",\"statusCode\":\"\",\"time\":20191216222655,\"type\":\"020\",\"version\":\"1.0\"}}"+"$_$";
        try {
            ctx.channel().writeAndFlush(Unpooled.copiedBuffer(wifi.getBytes("UTF-8")));
            System.out.println("wifi设置："+wifi);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    public static void sendHeartBeat(){
        for (;;){
            try {
                Thread.sleep(10*1000);
                String heartBeat = "{\"head\":{\"contentCode\":\"UTF-8\",\"packetId\":201912161706173,\"length\":0,\"packetSize\":0,\"sessionID\":6,\"type\":\"002\",\"version\":\"1.0\",\"time\":20191216170617,\"seq\":1,\"statusCode\":\"\"}}"+"$_$";
                ctx.channel().writeAndFlush(Unpooled.copiedBuffer(heartBeat.getBytes("UTF-8")));
                System.out.println("发心跳："+heartBeat);
            } catch (InterruptedException e) {
                e.printStackTrace();
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
    }
}
