package com.yr.net;

import com.yr.net.packet.PacketType;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.junit.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;

/**
 * The type Tcp client.
 *
 * @author dengbp
 * @ClassName TcpClient
 * @Description TODO
 * @date 2018 /12/25 下午12:43
 */
@Slf4j
public class TcpClient {

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     * @throws InterruptedException the interrupted exception
     */
    public static void main(String[] args) throws InterruptedException, IOException {
        connect();

//        for (int i=1;i<50000;i++){
//            Thread.sleep(100);
//            log.info("start thread no:{}",i);
//            new Thread(new Runnable() {
//                @Override
//                public void run() {
//                    try {
//                        connect();
//                    } catch (InterruptedException e) {
//                        e.printStackTrace();
//                    }
//                }
//            }).start();
//        }
    }

    public static void connect() throws InterruptedException, IOException {
        EventLoopGroup group = new NioEventLoopGroup();
        try{
            Bootstrap clientBootstrap = new Bootstrap();

            clientBootstrap.group(group);
            clientBootstrap.channel(NioSocketChannel.class);
            clientBootstrap.remoteAddress(new InetSocketAddress("localhost", 10086));
            clientBootstrap.handler(new ChannelInitializer<SocketChannel>() {
                protected void initChannel(SocketChannel socketChannel) throws Exception {
                    socketChannel.pipeline().addLast(new ClientHandler());
                }
            });
            ChannelFuture channelFuture = clientBootstrap.connect().sync();
            Channel ch = channelFuture.channel();

            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
            int i =0;
            while (i<100) {
                String msg = console.readLine();
                if (StringUtils.isBlank(msg)) {
                    continue;
                }  else {
                    ch.writeAndFlush(msg);
                    System.out.println("(客户端发送指令)："+ msg);
                }
                i++;
            }
            ch.closeFuture().sync();
            System.out.println("exit...");
        } finally {
            group.shutdownGracefully().sync();
        }
    }

    @Test
    public void tessst(){
        PacketType typeByCode = PacketType.getTypeByCode("003");

    }
}
