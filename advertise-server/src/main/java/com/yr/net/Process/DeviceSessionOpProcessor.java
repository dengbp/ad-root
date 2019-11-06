package com.yr.net.Process;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Packet;
import com.yr.net.session.AppSession;
import com.yr.net.session.DeviceSession;
import com.yr.net.session.IoSession;
import com.yr.net.util.DateUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * @author dengbp
 * @ClassName SessionOpProcessor
 * @Description 设备session操作类
 * @date 2019/1/15 9:35 AM
 */
@Slf4j
public class DeviceSessionOpProcessor extends AbstractProcessor{

    @Override
    public void write(Channel channel, byte[] message) {
        channel.writeAndFlush(Unpooled.copiedBuffer(new String(message), CharsetUtil.UTF_8));
    }

    @Override
    public byte[] process() {
        byte[] data = null;
        try {
            AbstractPacket packet = (AbstractPacket)this.getSendQueue().take();
            String message = (String)packet.getBody().getPayload();
            data = message.getBytes();
            return data;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
