package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ErrorCode;
import com.yr.net.packet.PacketType;
import com.yr.net.session.IoSession;
import com.yr.net.session.SessionFactory;
import com.yr.net.util.DateUtil;
import com.yr.net.util.SpringUtil;
import io.netty.channel.ChannelId;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;

import java.util.List;

/**
 * @author dengbp
 * @ClassName HeartBeatFilter
 * @Description TODO
 * @date 2019-11-12 19:38
 */
@Slf4j
public class HeartBeatFilter extends IoFilterAdapter {
    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket message) throws Exception {
        if (StringUtils.equals(PacketType.heartBeat.getCode(),message.getHead().getType())){
            Object heartBeat = JSONObject.toJSON(message);
            log.info("received heart-beat from client:{}", heartBeat);
            this.setOnline(message.getHead().getSessionID());
            this.sessionCheck(message,session.getChannel().id());
            nextFilter.messageSent(session,message);
            log.info("response heart-beat to client:{}", heartBeat);
            return;
        }
        nextFilter.messageReceived(session, message);
    }

    private void setOnline(Long id){
        DeviceInfoMapper deviceInfoMapper = SpringUtil.getBean(DeviceInfoMapper.class);
        DeviceInfoCriteria deviceInfoCriteria = new DeviceInfoCriteria();
        DeviceInfoCriteria.Criteria criteria = deviceInfoCriteria.createCriteria();
        criteria.andIdEqualTo(id);
        criteria.andEnabledEqualTo(new Byte("1"));
        List<DeviceInfo> list =  deviceInfoMapper.selectByExample(deviceInfoCriteria);
        if (list==null || list.isEmpty()){
            return;
        }
        DeviceInfo deviceInfo = deviceInfoMapper.selectByExample(deviceInfoCriteria).get(0);
        if (deviceInfo != null){
            deviceInfo.setOnlineStatus(Byte.valueOf("2"));
            deviceInfo.setLastOnlineTime(DateUtil.getCurrentDateTimeToStr());
            /** 更新状态 */
            deviceInfoMapper.updateByPrimaryKeySelective(deviceInfo);
            log.info("更新在线状态成功设备id[{}]",id);
        }
    }

    private void sessionCheck(AbstractPacket packet, ChannelId channelId){
        AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
        Long id = packet.getHead().getSessionID();
        Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(id.toString()));
        if(attribute.get() == null){
            log.warn("sessionId[{}],session维护丢失",id);
            attribute.setIfAbsent(channelId.asLongText());
            Attribute test = SessionFactory.getAttributeMap().attr(AttributeKey.valueOf(id.toString()));
            Object temp = test.get();
            if (temp != null){
                log.info("sessionId[{}],session丢失修复成功",id);
            }
            return;
        }
    }
}
