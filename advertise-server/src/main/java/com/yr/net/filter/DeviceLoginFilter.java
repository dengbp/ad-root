package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import com.yr.net.device.codec.MsgDecoder;
import com.yr.net.entity.DeviceGpsLog;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ErrorCode;
import com.yr.net.packet.PacketType;
import com.yr.net.session.IoSession;
import com.yr.net.util.SpringUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;

import java.util.Map;

/**
 * @author dengbp
 * @ClassName ParseMessageFilter
 * @Description 解析报文过滤器
 * @date 2019/2/20 2:32 PM
 */
@Slf4j
public class DeviceLoginFilter extends IoFilterAdapter {

    private final String SPLIT = ",";
    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method...");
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
        if (StringUtils.equals(PacketType.auth.getCode(),packet.getHead().getType())){
            packet.getHead().setStatusCode(ErrorCode.success.getCode());
            if(packet.getBody().getPayload() == null){
                log.error("认证失败，未传入相应设备的mac地址");
                return;
            }
            String authResp = JSONObject.toJSONString(packet);
            this.updateSdkV(packet);
            packet.getBody().setPayload(null);
            nextFilter.messageSent(session,packet);
            log.info("认证成功响应:{}",authResp);
            return;
        }
        nextFilter.messageReceived(session, packet);
    }

    private void updateSdkV(AbstractPacket packet){
        DeviceInfoMapper bean = SpringUtil.getBean(DeviceInfoMapper.class);
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setAppVersion(packet.getHead().getAppVersion());
        DeviceInfoCriteria deviceInfoCriteria = new DeviceInfoCriteria();
        DeviceInfoCriteria.Criteria criteria = deviceInfoCriteria.createCriteria();
        Map mapType = (Map)packet.getBody().getPayload();
        criteria.andMacAddEqualTo(mapType.get("device").toString());
        bean.updateByExampleSelective(deviceInfo,deviceInfoCriteria);
    }

    private void publish(NextFilter nextFilter, IoSession session,AbstractPacket packet,String msgStr,String to) throws Exception {
        DeviceGpsLog deviceGpsLog = MsgDecoder.getInstance().byte2PackageData(msgStr).convertLocationMsg();
        String pgsStr = JSONObject.toJSONString(deviceGpsLog);
        packet.getHead().setFrom(deviceGpsLog.getDeviceId());
        packet.getHead().setTo(to);
        packet.getHead().setType(PacketType.gps.getCode());
        packet.getHead().setContentCode("UTF-8");
        packet.getBody().setPayload(pgsStr);
        log.info("开始发布订阅信息...");
        nextFilter.exchange(session,packet);
    }

    @Override
    public void messageSent(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        log.info("call messageSent[{}] method ...",packet.getBody().getPayload());
        nextFilter.messageSent(session,packet);
    }

    @Override
    public void filterClose(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call filterClose method...");
        nextFilter.filterClose(session);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
