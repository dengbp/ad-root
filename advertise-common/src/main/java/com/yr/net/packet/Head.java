package com.yr.net.packet;

import lombok.Data;

/**
 * @author dengbp
 * @ClassName Head
 * @Description TODO
 * @date 2019/2/22 12:44 AM
 */
@Data
public class Head {
    /** 数据包id */
    private long packetId;
    /** 数据包大小 */
    private int packetSize;
    /** 数据包body部分使用的编码 */
    private String contentCode;
    /** 包创建时间格式：yyyyMMddHHmmss */
    private Long createTime;
    /** 用户id、设备号 */
    private Long id;

    /** 001:认证,002:心跳,003:指令 PacketType*/
    private String type;

    /** 手机号、设备编码 */
    private String from;

    /** 车载设备号、用户id */
    private String to;

    /** 当年时间，格式：yyyyMMddHHmmss */
    private long time;

    /** 版本号，当前版本：1.0 */
    private final String version = "1.0";

    /** payload 大小 */
    private int length;

    /** 数据包结尾标识符 */
    private String payloadEndTag;
    /** 服务端响应给终端的异常码ErrorCode*/
    private String statusCode;
    /** 包序列,响应包seq一样 */
    private Long seq;
    /** 对应设备主键 */
    private Long sessionID;
    /** apk 当前使用版本 */
    private String appVersion;

    public Head(long packetId, int packetSize, String contentCode, Long createTime, Long id, String type, String from, String to, long time,  int length, String payloadEndTag, String statusCode) {
        this.packetId = packetId;
        this.packetSize = packetSize;
        this.contentCode = contentCode;
        this.createTime = createTime;
        this.id = id;
        this.type = type;
        this.from = from;
        this.to = to;
        this.time = time;
        this.length = length;
        this.payloadEndTag = payloadEndTag;
        this.statusCode = statusCode;
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 11:16 PM 2019/2/26
     * @param packetId:packetId,id:用户id、设备号, type:PacketType, from:手机唯一编码、设备编码, to:车载设备号、用户id]
     * @return
     **/
    public Head(long packetId,Long id, String type, String from, String to) {
        this.packetId = packetId;
        this.id = id;
        this.type = type;
        this.from = from;
        this.to = to;
    }

    public Head(){

    }
}
