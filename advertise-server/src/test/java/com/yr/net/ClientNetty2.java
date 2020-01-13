package com.yr.net;

import io.netty.bootstrap.Bootstrap;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;

import java.io.UnsupportedEncodingException;

/**
 * @author dengbp
 * @ClassName ClientNetty2
 * @Description TODO
 * @date 2019-11-09 15:29
 */
public class ClientNetty2 {
    public final static String PACKAGE_END="$_$";
    // 要请求的服务器的ip地址
    private String ip;
    // 服务器的端口
    private int port;

    public ClientNetty2(String ip, int port){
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

        String register = "{\"body\":{\"payload\":{\"device\":\"74:EE:2A:8D:CD:95\"}},\"head\":{\"appVersion\":\"1.3:48\",\"contentCode\":\"UTF-8\",\"length\":0,\"packetId\":\"201912162226460\",\"packetSize\":0,\"seq\":0,\"sessionID\":\"\",\"statusCode\":\"\",\"time\":20191216222646,\"type\":\"001\",\"version\":\"1.0\"}}";


       // for (int i=0;i<100;i++){

            // 发送客户端的请求
            cf.channel().writeAndFlush(Unpooled.copiedBuffer((register+ PACKAGE_END).getBytes("UTF-8")));
            Thread.sleep(13000);
       // }


        // 等待直到连接中断
        cf.channel().closeFuture().sync();
    }

    public static void main(String[] args) throws UnsupportedEncodingException, InterruptedException {
        //new ClientNetty2("106.52.92.47", 10086).action();
        new ClientNetty2("127.0.0.1", 10086).action();
    }
}
