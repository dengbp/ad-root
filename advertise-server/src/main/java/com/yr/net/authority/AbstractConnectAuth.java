package com.yr.net.authority;

import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.SessionFactory;
import com.yr.net.util.DateUtil;
import com.yr.net.util.SpringUtil;
import io.netty.channel.Channel;

import java.util.List;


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
     * @param macAddr macAddr
     * @param terminalType 终端类型
     * @return boolean
     **/
    protected boolean authorization(String sessionKey,String macAddr,TerminalType terminalType,DeviceInfo temp){
        /**根据id查数据库是否有该用户，没有则关闭连接，有则如下操作,设置属性等 */
//        if(terminalType.equals(TerminalType.USER)){
//            CustomerRepository customerRepository = SpringUtil.getBean(CustomerRepository.class);
//            Customer customer = customerRepository.findById(sessionId);
//            return customer==null?false:true;
//        }
        /**根据id查数据库是否有该设备，没有则关闭连接，有则如下操作,设置属性等  */
        if (terminalType.equals(TerminalType.DEVICE)){
            DeviceInfoMapper deviceInfoMapper = SpringUtil.getBean(DeviceInfoMapper.class);
            DeviceInfoCriteria deviceInfoCriteria = new DeviceInfoCriteria();
            DeviceInfoCriteria.Criteria criteria = deviceInfoCriteria.createCriteria();
            criteria.andMacAddEqualTo(macAddr.toString());
            criteria.andEnabledEqualTo(new Byte("1"));
            List<DeviceInfo> list =  deviceInfoMapper.selectByExample(deviceInfoCriteria);
            if (list==null || list.isEmpty()){
                return false;
            }
            DeviceInfo deviceInfo = deviceInfoMapper.selectByExample(deviceInfoCriteria).get(0);
            if (deviceInfo != null){
                deviceInfo.setOnlineStatus(Byte.valueOf("2"));
                deviceInfo.setLastOnlineTime(DateUtil.getCurrentDateTimeToStr());
                /** 更新状态 */
                deviceInfoMapper.updateByPrimaryKeySelective(deviceInfo);
                temp.setId(deviceInfo.getId());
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
