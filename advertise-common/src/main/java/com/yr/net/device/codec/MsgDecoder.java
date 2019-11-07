package com.yr.net.device.codec;

import com.yr.net.common.DeviceConstant;
import com.yr.net.entity.DeviceGpsLog;
import com.yr.net.entity.PackageData;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @version : 1.0
 * @ClassName: MessageConvertUtil
 * @Description: 报文解析
 * @Auther: caizp
 * @Date: 2019-02-10 14:56
 **/
@Slf4j
public class MsgDecoder implements Serializable {

    private static MsgDecoder instance = new MsgDecoder();

    private PackageData packageData;

    public static MsgDecoder getInstance(){
        return instance;
    }

    /**
     * 转换字符串类型的GPS报文转换成实体类
     * @param message
     */
    public MsgDecoder byte2PackageData(String message) throws Exception {
        MsgDecoder instance = MsgDecoder.getInstance();
        byte[] bytes1 = MsgDecoder.parseHexStr2bytes(message);

        ByteBuffer msg = ByteBuffer.wrap(bytes1);
        byte msgFlag = msg.get();
        if (msgFlag != DeviceConstant.PROTOCOL_HEAD_FLAG) {
            log.warn("协议头不正确,msgid:{}", msgFlag);
            return null;
        }
        String devId = getPosBytes(msg, 0, 5);//终端ID号
        log.info("终端id:{}", devId);
        byte b = msg.get();
        int protocolNo = b >> 4;//协议号
        int msgType = 0x0F & b;
        int dataLength = new BigInteger(getPosBytes(msg, 0, 2), 16).intValue();

        //消息体
        byte[] bs = new byte[dataLength];
        msg.get(bs, 0, dataLength);
        ByteBuffer msgBody = ByteBuffer.wrap(bs);//消息体
        String msgNo = parseByte2Hex(msg.get(msg.limit() - 1));//流水号

        PackageData packageData = new PackageData(devId, protocolNo, msgType, msgBody, msgNo);
        this.packageData = packageData;
        return this;


    }

    public DeviceGpsLog convertLocationMsg() throws Exception{
        DeviceGpsLog gpsInfo = new DeviceGpsLog();

        ByteBuffer msg = this.packageData.getMsgBody();
        gpsInfo.setDeviceId(this.packageData.getDeviceId());
        String posBytes = getPosBytes(msg, 0, 6);
        SimpleDateFormat sdf = new SimpleDateFormat("MMddyyhhmmss");
        Date msgTime = sdf.parse(posBytes);
        gpsInfo.setGpsTime(msgTime);
        String lat1 = parseByte2Hex(msg.get());
        String lat2 = parseByte2Hex(msg.get());
        String lat3 = parseByte2Hex(msg.get());
        String lat4 = parseByte2Hex(msg.get());
        BigDecimal latitude = parseGpsInfo(lat1,lat2,lat3,lat4);
        gpsInfo.setLatitude(latitude);
        String lon1 = parseByte2Hex(msg.get());
        String lon2 = parseByte2Hex(msg.get());
        String lon3 = parseByte2Hex(msg.get());
        String lon4 = parseByte2Hex(msg.get());
        byte b1 = msg.get();
        int lon5 = Math.abs(b1 >> 4);
        int isLocated = 0x0F & b1;//是否定位
        int locatedFlag = isLocated >> 24;
        gpsInfo.setIsLocated((short)locatedFlag); //TODO 数据类型不合适,应为byte!!!!
        BigDecimal longitude = parseGpsInfo(lon1,lon2,lon3,lon4,lon5+"");
        gpsInfo.setLongitude(longitude);
        log.info("gps :{},{}",latitude,longitude);

        byte speed = msg.get();
        // todo 当前速度,以节为单位,不公里/小时转换时需要乘以 1.85. (数据类型不合适)
        gpsInfo.setGpsSpeed(new BigInteger(parseByte2Hex(speed),16).intValue());
        byte direction = msg.get();
        gpsInfo.setDirection(new BigInteger(parseByte2Hex(direction),16).intValue()*2);
        byte temperature = msg.get();
        gpsInfo.setCarTemperature(new BigDecimal(new BigInteger(parseByte2Hex(temperature),16)));

        //解析车辆状态
        short[] firstIndexStatus = getStatus(msg);
        gpsInfo.setTrunkStatus(firstIndexStatus[0]);//尾箱状态
        gpsInfo.setHeadlightStatus(firstIndexStatus[1]);//大灯状态

        short[] secondIndexStatus = getStatus(msg);
        gpsInfo.setFlashStatus(secondIndexStatus[0]);
        gpsInfo.setFramStatus(secondIndexStatus[1]);
        gpsInfo.setFatigueStatus(secondIndexStatus[2]);//疲劳驾驶
        gpsInfo.setTowStatus(secondIndexStatus[3]);//拖吊报警
        short[] thirdIndexStatus = getStatus(msg);
        gpsInfo.setPowerStatus(thirdIndexStatus[0]);//电源状态
        gpsInfo.setOilElecStatus(thirdIndexStatus[1]);//断油电状态
        gpsInfo.setSosStatus(thirdIndexStatus[2]);//sos状态
        gpsInfo.setGpsAntennaBrokeStatus(thirdIndexStatus[3]);//gps天线状态
        gpsInfo.setOverspeedStatus(thirdIndexStatus[5]);//是否超速
        short[] fourthIndexStatus = getStatus(msg);
        gpsInfo.setAccStatus(fourthIndexStatus[0]);//acc状态
        gpsInfo.setEngineStatus(fourthIndexStatus[1]);//发动机状态
        gpsInfo.setBrakeStatus(fourthIndexStatus[2]);//刹车状态
        gpsInfo.setAirConditionerStatus(fourthIndexStatus[5]);//空调状态
        gpsInfo.setDoorStatus(fourthIndexStatus[6]);//车门状态
        //TODO gps信号1+信号2
        //gpsInfo.setSignalStatus();//信号好，差
        String mileageStr = getPosBytes(msg,0,4);
        int mileage = new BigInteger(mileageStr, 16).intValue();
        gpsInfo.setGpsMileage(new BigDecimal(mileage));

        byte voltage = msg.get();//电压
        gpsInfo.setCarVoltage(new BigDecimal(new BigInteger(parseByte2Hex(voltage),16)).divide(
                new BigDecimal(10),1,BigDecimal.ROUND_DOWN));
        String baseStation = getPosBytes(msg,0,4);//基站信息
        log.info("end!");
        return gpsInfo;
    }

    public short[] getStatus(ByteBuffer msg){
        short[] carStatus = {0,0,0,0,0,0,0,0};
        byte stateByte = msg.get();
        String statusStr = Integer.toBinaryString(new BigInteger(parseByte2Hex(stateByte), 16).intValue());
        if (StringUtils.isNotBlank(statusStr) && statusStr.length()==8) {
            for (int i = 0; i < 4; i++) {
                carStatus[i]=Short.valueOf(statusStr.charAt(i) + "");
            }
        }
        return carStatus;
    }

    public static void main(String[] args) {
        try {
            MsgDecoder instance = MsgDecoder.getInstance();
            DeviceGpsLog deviceGpsLog = instance.byte2PackageData("24618200067121001f16031917323522683726114156388f00070000c00000000015e8900000000000").convertLocationMsg();
//            PackageData packageData = instance.byte2PackageData(message);
//            DeviceGpsLog deviceGpsLog = instance.convertLocationMsg(packageData);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * 经纬度换算
     * DD*100 +( (MM.MMMM )/60)*100
     * 22 39 38 89 纬度(DDMM.MMMM->度+分=22.393889)
     * 11 40 36 77 5 经度(DDDMM.MMMM=11.4036775)
     * @return
     */
    private static BigDecimal parseGpsInfo(String ... args) {
        StringBuilder gpsMessage = new StringBuilder();
        for (String str :  args) {
            gpsMessage.append(str);
        }
        int length = gpsMessage.length();
        String part1 = gpsMessage.substring(0,length-6);
        String part2 = gpsMessage.substring(length-6,length-4)+"."+gpsMessage.substring(length-6,length);

        BigDecimal gpsData = new BigDecimal(part2).divide(new BigDecimal(60),7,BigDecimal.ROUND_DOWN).add(
                new BigDecimal(part1).setScale(6,BigDecimal.ROUND_DOWN));
        return gpsData;
    }

    /**
     * 获取指定位置字节数据
     * @param msg
     * @param offset
     * @param length
     * @return
     */
    public static String getPosBytes(ByteBuffer msg,int offset,int length){
        byte[] dataLengthArr = new byte[length];
        msg.get(dataLengthArr,offset,length);
        return parseBytes2Hex(dataLengthArr);
    }

    /**
     * 将16进制串转成二进制数组
     *
     * @param hexStr
     * @return
     */
    public static byte[] parseHexStr2bytes(String hexStr) {
        if (hexStr.length() < 1) {
            return null;
        }
        byte[] result = new byte[hexStr.length() / 2];
        for (int i = 0; i < result.length; i++) {
            int high = Integer.parseInt(hexStr.substring(2 * i, 2 * i + 1), 16);
            int low = Integer.parseInt(hexStr.substring(2 * i + 1, 2 * i + 2), 16);
            result[i] = (byte) (high * 16 + low);
        }
        return result;

    }

    /**
     * 将二进制转成16进制，加密时用(方式之一)
     *
     */
    public static String parseByte2Hex(byte b) {
        StringBuffer sb = new StringBuffer();
        String hex = Integer.toHexString( b &0xFF);
        if (hex.length() == 1) {
            hex = "0" + hex;
        }
        sb.append(hex.toUpperCase());
        return sb.toString();
    }

    /**
     * 将二进制转成16进制
     * @param bytes
     * @return
     */
    public static String parseBytes2Hex(byte[] bytes) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < bytes.length; i++) {
            String hex = Integer.toHexString(bytes[i] & 0xFF);
            if (hex.length() == 1) {
                hex = "0" + hex;
            }
            sb.append(hex.toUpperCase());
        }
        return sb.toString();
    }

    public PackageData getPackageData() {
        return packageData;
    }

    public void setPackageData(PackageData packageData) {
        this.packageData = packageData;
    }
}
