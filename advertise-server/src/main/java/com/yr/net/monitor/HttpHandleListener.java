package com.yr.net.monitor;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Packet;
import com.yr.net.packet.PacketType;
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

import java.util.ArrayList;
import java.util.List;

/**
 * @author dengbp
 * @ClassName Listener
 * @Description TODO
 * @date 2019-11-13 11:53
 */
public interface HttpHandleListener<T> {

    /**
     * Description todo
     * @param t t 
     * @Author dengbp
     * @Date 14:42 2019-11-13
     **/
    void listen(T t);


    /**
     * @param packet 数据包
     * @param exclude 需要被移除的key信息 不希望设备接收的信息
     * @param type  对应编码
     * @return
     */
    default Packet buildPacket(AbstractPacket packet, List<String> exclude, PacketType type){
        for ( String t: exclude) {
            ((JSONObject)packet.getBody().getPayload()).remove(t);
        }
        packet.getHead().setType(type.getCode());
        return packet;
    }

    /**
     * 通过macAdd地址获取设备
     * @param macAdd
     * @param i
     * @return
     */
    default List<DeviceInfo> getDevices(JSONArray macAdd, int i){
        DeviceInfoMapper deviceInfoMapper = SpringUtil.getBean(DeviceInfoMapper.class);
        DeviceInfoCriteria deviceInfoCriteria = new DeviceInfoCriteria();
        DeviceInfoCriteria.Criteria criteria = deviceInfoCriteria.createCriteria();
        criteria.andMacAddEqualTo(macAdd.get(i).toString());
        criteria.andEnabledEqualTo(new Byte("1"));
        return deviceInfoMapper.selectByExample(deviceInfoCriteria);
    }

    default void tests(JSONArray macAdd, AbstractPacket packet){
        for(int i = 0; i < macAdd.size();i++ ) {
            List<DeviceInfo> list = this.getDevices(macAdd,0);
            if(list.size() < 1){
    //            log.warn("设备[{}]不存在或已弃用",macAdd.get(i).toString());
                continue;
            }
            AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
            Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(list.get(0).getId().toString()));
            Object channelId = attribute.get();
            if(channelId == null){
    //            log.warn("设备[{}]没有上线",macAdd.get(i).toString());
                continue;
            }
            AbstractIoSession abstractIoSession = SessionFactory.get((String) channelId);
            Channel channel = abstractIoSession.getChannel();
            List<String> exclude = new ArrayList<>();
            exclude.add("macAdd");
            channel.writeAndFlush(Unpooled.copiedBuffer(JSONObject.toJSONString(buildPacket(packet,exclude,PacketType.playList)), CharsetUtil.UTF_8));
        }

    }
}
