package com.yr.net.authority;

import com.yr.net.entity.Customer;
import com.yr.net.entity.DeviceInfo;
import com.yr.net.entity.DeviceKey;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.SessionFactory;
import com.yr.net.util.DateUtil;
import com.yr.net.util.SpringUtil;
import io.netty.channel.Channel;

import javax.cache.Cache;


/**
 * @author dengbp
 * @ClassName AbstractConnectAuth
 * @Description TODO
 * @date 2019/3/11 11:37 AM
 */
public abstract class AbstractConnectAuth {

    /**
     * Description doto
     * @Author dengbp
     * @Date 11:39 AM 2019/3/11
     * @param channel channel
     * @param msg msg
     * @return boolean
     **/
    public abstract boolean auth(Channel channel, Object msg);

    /**
     * Description doto
     * @Author dengbp
     * @Date 2:14 PM 2019/3/11
     * @param channel channel
     * @param sessionId sessionId
     * @return com.yr.net.session.AbstractIoSession
     **/
    protected abstract AbstractIoSession initSession(Channel channel,Long sessionId);

    /**
     * Description doto
     * @Author dengbp
     * @Date 11:51 AM 2019/3/11
     * @param sessionKey channelId
     * @param sessionId sessionId
     * @param terminalType 终端类型
     * @return boolean
     **/
    protected boolean authorization(String sessionKey,Long sessionId,TerminalType terminalType){
        /**根据id查数据库是否有该用户，没有则关闭连接，有则如下操作,设置属性等 */
        if(terminalType.equals(TerminalType.USER)){
            CustomerRepository customerRepository = SpringUtil.getBean(CustomerRepository.class);
            Customer customer = customerRepository.findById(sessionId);
            return customer==null?false:true;
        }
        /**根据id查数据库是否有该设备，没有则关闭连接，有则如下操作,设置属性等  */
        if (terminalType.equals(TerminalType.DEVICE)){
            DeviceInfoRepository deviceInfoRepository = SpringUtil.getBean(DeviceInfoRepository.class);
            DeviceInfo deviceKeyDeviceInfoEntry = deviceInfoRepository.findByEquipmentSn(sessionId.toString());
            if (deviceKeyDeviceInfoEntry != null){
                deviceKeyDeviceInfoEntry.setOnlineStatus(Byte.valueOf("2"));
                deviceKeyDeviceInfoEntry.setLastOnlineTime(new Long(DateUtil.getCurrentDateTimeToStr()));
                /** 更新状态 */
                deviceInfoRepository.save(new DeviceKey(deviceKeyDeviceInfoEntry.getDeviceId(),deviceKeyDeviceInfoEntry.getDeviceType()),deviceKeyDeviceInfoEntry);
                return true;
            }
        }
        return false;
    }

    protected boolean isAuthored(String sessionKey){
        return SessionFactory.containsKey(sessionKey);
    }

    enum TerminalType{
        DEVICE,
        USER;
    }
}
