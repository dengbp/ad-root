package com.yr.net.monitor;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import com.yr.net.packet.*;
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

/**
 * @author dengbp
 * @ClassName DownloadListener
 * @Description TODO
 * @date 2019-11-13 11:57
 */
@Slf4j
public class DownloadListener implements HttpHandleListener<AbstractPacket> {
    private DeviceInfoMapper deviceInfoMapper = SpringUtil.getBean(DeviceInfoMapper.class);
    @Override
    public void listen(AbstractPacket packet) {
        JSONObject payload = (JSONObject)packet.getBody().getPayload();
        JSONArray macAdd = payload.getJSONArray("macAdd");
        for(int i = 0; i < macAdd.size();i++ ) {
            List<DeviceInfo> list = this.getDevices(macAdd,i);
            if(list.size() < 1){
                log.warn("设备[{}]不存在或已弃用",macAdd.get(i).toString());
                continue;
            }
            AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
            Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(list.get(0).getId().toString()));
            Object channelId = attribute.get();
            if(channelId == null){
                log.warn("设备[{}]没有上线",macAdd.get(i).toString());
                continue;
            }
            AbstractIoSession abstractIoSession = SessionFactory.get((String) channelId);
            Channel channel = abstractIoSession.getChannel();
            channel.writeAndFlush(Unpooled.copiedBuffer(JSONObject.toJSONString(buildPacket(packet,"macAdd")), CharsetUtil.UTF_8));
        }
    }

    private List<DeviceInfo> getDevices(JSONArray macAdd,int i){
        DeviceInfoCriteria deviceInfoCriteria = new DeviceInfoCriteria();
        DeviceInfoCriteria.Criteria criteria = deviceInfoCriteria.createCriteria();
        criteria.andMacAddEqualTo(macAdd.get(i).toString());
        criteria.andEnabledEqualTo(new Byte("1"));
        return deviceInfoMapper.selectByExample(deviceInfoCriteria);
    }

    private static Packet buildPacket(AbstractPacket packet, String exclude){
        ((JSONObject)packet.getBody().getPayload()).remove(exclude);
        packet.getHead().setType(PacketType.downloadRes.getCode());
        return packet;
    }
}
