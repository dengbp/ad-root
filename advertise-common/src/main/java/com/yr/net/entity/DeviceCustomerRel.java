package com.yr.net.entity;

import org.apache.ignite.cache.query.annotations.QuerySqlField;

import java.io.Serializable;

/**
 * Description 设备绑定规则：一个设备只能有一个用户绑定，
 * 一个用户可以绑定多个设备。即：用户与设备的关系是多对一
 * @Author dengbp
 * @Date 12:11 AM 2019/2/22
 * @param
 * @return
 **/
public class DeviceCustomerRel implements Serializable {

    @QuerySqlField
    private Long id;
    @QuerySqlField
    private Long customerId;
    @QuerySqlField
    private Long deviceId;
    @QuerySqlField
    private String carNo;

    private static final long serialVersionUID = 1L;

    public DeviceCustomerRel(){

    }

    public DeviceCustomerRel(Long id,Long customerId, Long deviceId,String carNo) {
        this.id = id;
        this.customerId = customerId;
        this.deviceId = deviceId;
        this.carNo = carNo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public String getCarNo() {
        return carNo;
    }

    public void setCarNo(String carNo) {
        this.carNo = carNo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", customerId=").append(customerId);
        sb.append(", carNo=").append(carNo);
        sb.append(", deviceId=").append(deviceId);
        sb.append("]");
        return sb.toString();
    }
}