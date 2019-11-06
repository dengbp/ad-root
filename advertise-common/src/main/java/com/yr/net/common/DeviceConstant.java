package com.yr.net.common;

/**
 * @version : 1.0
 * @ClassName: DeviceConstant
 * @Description: TODO
 * @Auther: caizp
 * @Date: 2019-02-23 18:40
 **/
public class DeviceConstant {

    /**
     * 协议头标识
     */
    public static byte PROTOCOL_HEAD_FLAG = 0x24;

    /**
     * 实时定位
     */
    public static int msg_id_terminal_location_info_upload = 0x0001;

    /**
     * 盲区补报
     */
    public static int msg_id_history_location_info_upload = 0x0003;

    /**
     * 打包数据
     */
    public static int msg_id_pack_info_upload = 0x0004;

    /**
     * OBD数据
     */
    public static int msg_id_obd_info_upload = 0x0005;



}
