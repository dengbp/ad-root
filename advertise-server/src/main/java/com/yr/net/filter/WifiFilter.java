package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.PacketType;
import com.yr.net.session.IoSession;
import com.yr.net.util.SpringUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @Auther:baiyang
 * @Date:2019-11-20 15:30
 */
@Slf4j
public class WifiFilter extends IoFilterAdapter {
    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method... DownloadFilter");
        nextFilter.sessionClosed(session);
    }

    @Override
    public void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception {
        cause.printStackTrace();
        log.error(cause.getMessage());
        nextFilter.exceptionCaught(session,cause);
    }

    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        if(PacketType.wifiMessage == PacketType.getTypeByCode(packet.getHead().getType())){
            DeviceInfoMapper deviceInfoMapper = SpringUtil.getBean(DeviceInfoMapper.class);
            DeviceInfo deviceInfo = new DeviceInfo();
            JSONObject payload = (JSONObject) packet.getBody().getPayload();
            deviceInfo.setId(packet.getHead().getSessionID());
            deviceInfo.setWifiNameUse(payload.getString("wifiNameUse"));
            deviceInfo.setWifiNameUsePassword(payload.getString("wifiNameUsePassword"));
            deviceInfo.setWifiNameCanuseeOne(payload.getString("wifiNameCanuseeOne"));
            deviceInfo.setWifiNameCanuseePasswordOne(payload.getString("wifiNameCanuseePasswordOne"));
            deviceInfo.setWifiNameCanuseeTwo(payload.getString("wifiNameCanuseeTwo"));
            deviceInfo.setWifiNameCanuseePasswordTwo(payload.getString("wifiNameCanuseePasswordTwo"));
            deviceInfoMapper.updateByPrimaryKeySelective(deviceInfo);
            log.info("备用wifi信息成功响应:{}", JSONObject.toJSONString(packet));
            return;
        }
        nextFilter.messageReceived(session, packet);
    }
}
