package com.yr.net.entity;

import java.nio.ByteBuffer;

/**
 * @version : 1.0
 * @ClassName: PackageData
 * @Description: 封装报文解析消息类
 * @Auther: eaglecai
 * @Date: 2019-02-23 15:49
 **/
public class PackageData {

    /**
     * 设备号
     */
    private String deviceId;

    /**
     * 协议版本号
     */
    private int protocolNo;

    /**
     * 消息类型
     */
    private int msgType;

    /**
     * 消息体
     */
    private ByteBuffer msgBody;

    /**
     * 消息流水号
     */
    private String msgNo;

    public PackageData() {
    }

    public PackageData(String deviceId, int protocolNo, int msgType, ByteBuffer msgBody, String msgNo) {
        this.deviceId = deviceId;
        this.protocolNo = protocolNo;
        this.msgType = msgType;
        this.msgBody = msgBody;
        this.msgNo = msgNo;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setProtocolNo(int protocolNo) {
        this.protocolNo = protocolNo;
    }

    public void setMsgType(int msgType) {
        this.msgType = msgType;
    }

    public void setMsgBody(ByteBuffer msgBody) {
        this.msgBody = msgBody;
    }

    public void setMsgNo(String msgNo) {
        this.msgNo = msgNo;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public int getProtocolNo() {
        return protocolNo;
    }

    public int getMsgType() {
        return msgType;
    }

    public ByteBuffer getMsgBody() {
        return msgBody;
    }

    public String getMsgNo() {
        return msgNo;
    }
}
