package com.yr.net.analysis;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Body;
import com.yr.net.packet.Head;
import com.yr.net.packet.SendPacket;
import com.yr.net.queue.HttpReqQueue;
import com.yr.net.queue.Queue;
import com.yr.net.queue.QueueManager;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.SessionFactory;
import com.yr.net.util.SpringUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class HttpAnalysis {



    public static void analysisHttp(){
        Queue queue = (HttpReqQueue) QueueManager.getQueue(QueueManager.QueueType.HTTP_QUEUE);
        DeviceInfoMapper deviceInfoMapper = SpringUtil.getBean(DeviceInfoMapper.class);
        for ( ;; ){
            // 从HTTP队列中获取body
            Body body = (Body) queue.poll();
            if(body == null){
                try {
                    Thread.sleep(3000);
                    continue;
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            JSONObject payload = JSONObject.parseObject((String)body.getPayload());
            JSONArray macadd = payload.getJSONArray("macadd");
            for(int i = 0; i < macadd.size();i++ ) {
                AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
                DeviceInfoCriteria deviceInfoCriteria = new DeviceInfoCriteria();
                DeviceInfoCriteria.Criteria criteria = deviceInfoCriteria.createCriteria();
                criteria.andMacAddEqualTo(macadd.get(i).toString());
                criteria.andEnabledEqualTo(new Byte("1"));
                List<DeviceInfo> list =  deviceInfoMapper.selectByExample(deviceInfoCriteria);
                if(list.size() < 1){
                    log.warn("{}设备不存在或已弃用",macadd.get(i).toString());
                    continue;
                }
                Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(list.get(0).getId().toString()));
                Object channelId = attribute.get();
                if(channelId == null){
                    log.warn("{}设备没有上线",macadd.get(i).toString());
                    continue;
                }
                AbstractIoSession abstractIoSession = SessionFactory.get((String) channelId);
                Channel channel = abstractIoSession.getChannel();

                AbstractPacket abstractPacket = new AbstractPacket();
                abstractPacket.setHead(new Head());
                abstractPacket.getHead().setId(list.get(0).getId());
                abstractPacket.setBody(body);
                SendPacket sendPacket = (SendPacket) AbstractPacket.createSuccessPacket(abstractPacket.getHead().getId());
                channel.writeAndFlush(Unpooled.copiedBuffer(JSONObject.toJSONString(sendPacket), CharsetUtil.UTF_8));
            }

        }
    }
}
