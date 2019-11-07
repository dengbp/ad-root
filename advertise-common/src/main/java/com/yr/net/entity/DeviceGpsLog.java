package com.yr.net.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

public class DeviceGpsLog implements Serializable {

    private Long logId;

    /**
     * 设备ID
     */
    private String deviceId;

    /**
     * 经度
     */
    private BigDecimal longitude;
    /**
     * 维度
     */
    private BigDecimal latitude;
    /**
     * 海拔
     */
    private BigDecimal altitude;
    /**
     * acc(点火)状态:1 ACC开, 0 ACC 关
     */
    private Short accStatus;

    private Integer obdSpeed;
    /**
     * 当前速度,以节为单位,不公里/小时转换时需要乘以 1.85.
     */
    private Integer gpsSpeed;
    /**
     * 当前方向,以度为单位,终端在上传,对其迕行了除 2 处理,所以,系统需乘以 2,则迓原为实际方向角度
     */
    private Integer direction;
    /**
     * 定位时间
     */
    private Date gpsTime;
    /**
     * 车内温度
     */
    private BigDecimal carTemperature;
    /**
     * 电压
     */
    private BigDecimal carVoltage;
    /**
     * 里程
     */
    private BigDecimal gpsMileage;
    /**
     * 是否定位(根据协议:应为byte 一个字节,4位表示)
     * bit0 是否定位:1表示定位,0表示盲区
     * bit1 表示N或S(南纬北纬):1表示N,0表示S
     * bit2 表示E或W:1表示E,0表示W
     * bit3 固定为1
     */
    private Short isLocated;
    /**
     * 尾箱状态:1 尾箱开,0 尾箱关
     */
    private Short trunkStatus;
    /**
     * 大灯状态:1 大灯开,0大灯关
     */
    private Short headlightStatus;
    /**
     * 拖车告警:1 拖车报警状态,2无拖车
     */
    private Short towStatus;
    /**
     * 疲劳驾驶:1 产生疲劳驾驶报警,2 无疲劳驾驶报警
     */
    private Short fatigueStatus;
    /**
     * 超速状态:1 产生超速驾驶,0正常
     */
    private Short overspeedStatus;

    private Short signalStatus;
    /**
     * 电源状态:1后备电源,0主电源
     */
    private Short powerStatus;
    /**
     * 发动机状态:1 发动机开,0 发动机关
     */
    private Short engineStatus;
    /**
     * 刹车状态:1 刹车,0 未刹车
     */
    private Short brakeStatus;
    /**
     * 空调状态:1 空调开,0 空调关
     */
    private Short airConditionerStatus;
    /**
     * 车门:1 开,0 关
     */
    private Short doorStatus;
    /**
     * 断油状态:1断油状态,0正常
     */
    private Short oilElecStatus;
    /**
     * SOS:1 SOS状态,0正常
     */
    private Short sosStatus;

    private Short gpsAntennaOpenStatus;
    /**
     * GPS天线状态:1天线开路,0正常
     */
    private Short gpsAntennaBrokeStatus;
    /**
     * flash:1 IC正常,0 异常
     */
    private Short flashStatus;
    /**
     * FRAM:1 IC正常,0 异常
     */
    private Short framStatus;

    private Long receiverTime;

    private Long insertTime;

    private static final long serialVersionUID = 1L;

    public DeviceGpsLog() {
    }

    public DeviceGpsLog(String deviceId, BigDecimal longitude, BigDecimal latitude, BigDecimal altitude, Short accStatus, Integer obdSpeed, Integer gpsSpeed, Integer direction, Date gpsTime, BigDecimal carTemperature, BigDecimal carVoltage, BigDecimal gpsMileage, Short isLocated, Short trunkStatus, Short headlightStatus, Short towStatus, Short fatigueStatus, Short overspeedStatus, Short signalStatus, Short powerStatus, Short engineStatus, Short brakeStatus, Short airConditionerStatus, Short doorStatus, Short oilElecStatus, Short sosStatus, Short gpsAntennaOpenStatus, Short gpsAntennaBrokeStatus, Short flashStatus, Short framStatus, Long receiverTime, Long insertTime) {
        this.deviceId = deviceId;
        this.longitude = longitude;
        this.latitude = latitude;
        this.altitude = altitude;
        this.accStatus = accStatus;
        this.obdSpeed = obdSpeed;
        this.gpsSpeed = gpsSpeed;
        this.direction = direction;
        this.gpsTime = gpsTime;
        this.carTemperature = carTemperature;
        this.carVoltage = carVoltage;
        this.gpsMileage = gpsMileage;
        this.isLocated = isLocated;
        this.trunkStatus = trunkStatus;
        this.headlightStatus = headlightStatus;
        this.towStatus = towStatus;
        this.fatigueStatus = fatigueStatus;
        this.overspeedStatus = overspeedStatus;
        this.signalStatus = signalStatus;
        this.powerStatus = powerStatus;
        this.engineStatus = engineStatus;
        this.brakeStatus = brakeStatus;
        this.airConditionerStatus = airConditionerStatus;
        this.doorStatus = doorStatus;
        this.oilElecStatus = oilElecStatus;
        this.sosStatus = sosStatus;
        this.gpsAntennaOpenStatus = gpsAntennaOpenStatus;
        this.gpsAntennaBrokeStatus = gpsAntennaBrokeStatus;
        this.flashStatus = flashStatus;
        this.framStatus = framStatus;
        this.receiverTime = receiverTime;
        this.insertTime = insertTime;
    }

    public Long getLogId() {
        return logId;
    }

    public void setLogId(Long logId) {
        this.logId = logId;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId == null ? null : deviceId.trim();
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getAltitude() {
        return altitude;
    }

    public void setAltitude(BigDecimal altitude) {
        this.altitude = altitude;
    }

    public Short getAccStatus() {
        return accStatus;
    }

    public void setAccStatus(Short accStatus) {
        this.accStatus = accStatus;
    }

    public Integer getObdSpeed() {
        return obdSpeed;
    }

    public void setObdSpeed(Integer obdSpeed) {
        this.obdSpeed = obdSpeed;
    }

    public Integer getGpsSpeed() {
        return gpsSpeed;
    }

    public void setGpsSpeed(Integer gpsSpeed) {
        this.gpsSpeed = gpsSpeed;
    }

    public Integer getDirection() {
        return direction;
    }

    public void setDirection(Integer direction) {
        this.direction = direction;
    }

    public Date getGpsTime() {
        return gpsTime;
    }

    public void setGpsTime(Date gpsTime) {
        this.gpsTime = gpsTime;
    }

    public BigDecimal getCarTemperature() {
        return carTemperature;
    }

    public void setCarTemperature(BigDecimal carTemperature) {
        this.carTemperature = carTemperature;
    }

    public BigDecimal getCarVoltage() {
        return carVoltage;
    }

    public void setCarVoltage(BigDecimal carVoltage) {
        this.carVoltage = carVoltage;
    }

    public BigDecimal getGpsMileage() {
        return gpsMileage;
    }

    public void setGpsMileage(BigDecimal gpsMileage) {
        this.gpsMileage = gpsMileage;
    }

    public Short getIsLocated() {
        return isLocated;
    }

    public void setIsLocated(Short isLocated) {
        this.isLocated = isLocated;
    }

    public Short getTrunkStatus() {
        return trunkStatus;
    }

    public void setTrunkStatus(Short trunkStatus) {
        this.trunkStatus = trunkStatus;
    }

    public Short getHeadlightStatus() {
        return headlightStatus;
    }

    public void setHeadlightStatus(Short headlightStatus) {
        this.headlightStatus = headlightStatus;
    }

    public Short getTowStatus() {
        return towStatus;
    }

    public void setTowStatus(Short towStatus) {
        this.towStatus = towStatus;
    }

    public Short getFatigueStatus() {
        return fatigueStatus;
    }

    public void setFatigueStatus(Short fatigueStatus) {
        this.fatigueStatus = fatigueStatus;
    }

    public Short getOverspeedStatus() {
        return overspeedStatus;
    }

    public void setOverspeedStatus(Short overspeedStatus) {
        this.overspeedStatus = overspeedStatus;
    }

    public Short getSignalStatus() {
        return signalStatus;
    }

    public void setSignalStatus(Short signalStatus) {
        this.signalStatus = signalStatus;
    }

    public Short getPowerStatus() {
        return powerStatus;
    }

    public void setPowerStatus(Short powerStatus) {
        this.powerStatus = powerStatus;
    }

    public Short getEngineStatus() {
        return engineStatus;
    }

    public void setEngineStatus(Short engineStatus) {
        this.engineStatus = engineStatus;
    }

    public Short getBrakeStatus() {
        return brakeStatus;
    }

    public void setBrakeStatus(Short brakeStatus) {
        this.brakeStatus = brakeStatus;
    }

    public Short getAirConditionerStatus() {
        return airConditionerStatus;
    }

    public void setAirConditionerStatus(Short airConditionerStatus) {
        this.airConditionerStatus = airConditionerStatus;
    }

    public Short getDoorStatus() {
        return doorStatus;
    }

    public void setDoorStatus(Short doorStatus) {
        this.doorStatus = doorStatus;
    }

    public Short getOilElecStatus() {
        return oilElecStatus;
    }

    public void setOilElecStatus(Short oilElecStatus) {
        this.oilElecStatus = oilElecStatus;
    }

    public Short getSosStatus() {
        return sosStatus;
    }

    public void setSosStatus(Short sosStatus) {
        this.sosStatus = sosStatus;
    }

    public Short getGpsAntennaOpenStatus() {
        return gpsAntennaOpenStatus;
    }

    public void setGpsAntennaOpenStatus(Short gpsAntennaOpenStatus) {
        this.gpsAntennaOpenStatus = gpsAntennaOpenStatus;
    }

    public Short getGpsAntennaBrokeStatus() {
        return gpsAntennaBrokeStatus;
    }

    public void setGpsAntennaBrokeStatus(Short gpsAntennaBrokeStatus) {
        this.gpsAntennaBrokeStatus = gpsAntennaBrokeStatus;
    }

    public Short getFlashStatus() {
        return flashStatus;
    }

    public void setFlashStatus(Short flashStatus) {
        this.flashStatus = flashStatus;
    }

    public Short getFramStatus() {
        return framStatus;
    }

    public void setFramStatus(Short framStatus) {
        this.framStatus = framStatus;
    }

    public Long getReceiverTime() {
        return receiverTime;
    }

    public void setReceiverTime(Long receiverTime) {
        this.receiverTime = receiverTime;
    }

    public Long getInsertTime() {
        return insertTime;
    }

    public void setInsertTime(Long insertTime) {
        this.insertTime = insertTime;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", logId=").append(logId);
        sb.append(", deviceId=").append(deviceId);
        sb.append(", longitude=").append(longitude);
        sb.append(", latitude=").append(latitude);
        sb.append(", altitude=").append(altitude);
        sb.append(", accStatus=").append(accStatus);
        sb.append(", obdSpeed=").append(obdSpeed);
        sb.append(", gpsSpeed=").append(gpsSpeed);
        sb.append(", direction=").append(direction);
        sb.append(", gpsTime=").append(gpsTime);
        sb.append(", carTemperature=").append(carTemperature);
        sb.append(", carVoltage=").append(carVoltage);
        sb.append(", gpsMileage=").append(gpsMileage);
        sb.append(", isLocated=").append(isLocated);
        sb.append(", trunkStatus=").append(trunkStatus);
        sb.append(", headlightStatus=").append(headlightStatus);
        sb.append(", towStatus=").append(towStatus);
        sb.append(", fatigueStatus=").append(fatigueStatus);
        sb.append(", overspeedStatus=").append(overspeedStatus);
        sb.append(", signalStatus=").append(signalStatus);
        sb.append(", powerStatus=").append(powerStatus);
        sb.append(", engineStatus=").append(engineStatus);
        sb.append(", brakeStatus=").append(brakeStatus);
        sb.append(", airConditionerStatus=").append(airConditionerStatus);
        sb.append(", doorStatus=").append(doorStatus);
        sb.append(", oilElecStatus=").append(oilElecStatus);
        sb.append(", sosStatus=").append(sosStatus);
        sb.append(", gpsAntennaOpenStatus=").append(gpsAntennaOpenStatus);
        sb.append(", gpsAntennaBrokeStatus=").append(gpsAntennaBrokeStatus);
        sb.append(", flashStatus=").append(flashStatus);
        sb.append(", framStatus=").append(framStatus);
        sb.append(", receiverTime=").append(receiverTime);
        sb.append(", insertTime=").append(insertTime);
        sb.append("]");
        return sb.toString();
    }
}