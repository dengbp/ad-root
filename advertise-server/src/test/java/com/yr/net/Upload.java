package com.yr.net;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;

/**
 * @Auther:baiyang
 * @Date:2019-11-28 15:40
 */

public class Upload {

    public static byte[] Conversion() throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] bytes = null;
        try {
            BufferedImage bi;
            File file = new File("/Users/baiyang/Desktop/f783b7eefd5dfb62fb71377aea3250b1.jpg");
            bi = ImageIO.read(file);
            ImageIO.write(bi, "jpg", baos);
            bytes= baos.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            baos.close();
        }

//        final FileInputStream fileInputStream = new FileInputStream(file);
//        byte[] bytes = new byte[fileInputStream.available()];
//        fileInputStream.read(bytes);
//        fileInputStream.close();
        return bytes;
    }

    public static void main(String[] args) {
        try {
            new Upload("127.0.0.1", 10086).action();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 要请求的服务器的ip地址
    private String ip;
    // 服务器的端口
    private int port;

    public Upload(String ip, int port){
        this.ip = ip;
        this.port = port;
    }

    // 请求端主题
    private void action() throws InterruptedException, UnsupportedEncodingException {

        EventLoopGroup bossGroup = new NioEventLoopGroup();

        Bootstrap bs = new Bootstrap();

        bs.group(bossGroup)
                .channel(NioSocketChannel.class)
                .option(ChannelOption.SO_KEEPALIVE, true)
                .handler(new ChannelInitializer<SocketChannel>() {
                    @Override
                    protected void initChannel(SocketChannel socketChannel) throws Exception {
                        // marshalling 序列化对象的解码
//                  socketChannel.pipeline().addLast(MarshallingCodefactory.buildDecoder());
                        // marshalling 序列化对象的编码
//                  socketChannel.pipeline().addLast(MarshallingCodefactory.buildEncoder());

                        // 处理来自服务端的响应信息
                        socketChannel.pipeline().addLast(new ClientHandler());
                    }
                });

        // 客户端开启
        ChannelFuture cf = bs.connect(ip, port).sync();
        byte[] conversion = null;
        try {
            conversion = Conversion();
        } catch (Exception e) {
            e.printStackTrace();
        }
        String reqStr = "{\"head\":{\"sessionID\":\"\",\"seq\":0,\"packetId\":301753153160876032,\"packetSize\":0,\"time\":\"20190309135600\",\"statusCode\":\"200\",\"type\":\"019\",\"contentCode\":\"UTF-8\",\"version\":\"v1.0\"},\"body\":{\"payload\":{\"Screenshot\":\"\"}}}";

        JSONObject j = (JSONObject) JSON.parse(reqStr);
        // for (int i=0;i<100;i++){
        j.getJSONObject("body").getJSONObject("payload").put("Screenshot",conversion);
        String s = j.toJSONString();
        byte[] bytes = s.getBytes("UTF-8");
        System.out.println(bytes.length+"");
        Object parse = JSON.parse(bytes);
        // 发送客户端的请求
        cf.channel().writeAndFlush(Unpooled.copiedBuffer(bytes));
        Thread.sleep(3000);
        // }


        // 等待直到连接中断
        cf.channel().closeFuture().sync();
    }

   /* public static void main(String[] args) throws UnsupportedEncodingException, InterruptedException {
        new ClientNetty2("127.0.0.1", 10086).action();
    }*/
}
