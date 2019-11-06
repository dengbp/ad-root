package com.yr.net.Process;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.util.DateUtil;
import io.netty.channel.Channel;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Locale;

/**
 * @author dengbp
 * @ClassName SessionOpProcessor
 * @Description app session操作类
 * @date 2019/1/15 9:35 AM
 */
@Slf4j
public class AppSessionOpProcessor extends AbstractProcessor{

    @Override
    public void write(Channel channel,byte[] message) {
        String sendMsg = new String(message);
        log.info("设备响应内容：{}",sendMsg);
        channel.writeAndFlush(new TextWebSocketFrame(sendMsg));
    }

    @Override
    public byte[] process() {
        byte[] data = null;
        try {
            AbstractPacket packet = (AbstractPacket)this.getSendQueue().take();
            packet.getHead().setCreateTime(new Long(DateUtil.format(new Date(),DateUtil.fullFormat2)));
            String message = JSONObject.toJSONString(packet);
            log.info("json转string后：{}",message);
            data = message.getBytes();
            return data;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
