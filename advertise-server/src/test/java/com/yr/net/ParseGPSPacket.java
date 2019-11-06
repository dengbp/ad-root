package com.yr.net;

import com.yr.net.device.codec.MsgDecoder;
import com.yr.net.entity.DeviceGpsLog;

/**
 * @author dengbp
 * @ClassName ParseGPSpacket
 * @Description TODO
 * @date 2019/3/12 12:58 PM
 */
public class ParseGPSPacket {

    public static void main(String[] args) throws Exception {
        String msg = "24618200067121001f12031912574822682140114158257f00070020c00000000015e7770000000035";

        DeviceGpsLog deviceGpsLog = MsgDecoder.getInstance().byte2PackageData(msg).convertLocationMsg();
        System.out.println(deviceGpsLog.getDeviceId());
    }
}
