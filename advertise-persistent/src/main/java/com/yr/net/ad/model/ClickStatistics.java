package com.yr.net.ad.model;

import java.io.Serializable;

public class ClickStatistics implements Serializable {
    private Integer clickId;

    private Integer deviceId;

    private Integer clickTotal;

    private Integer recordDate;

    private static final long serialVersionUID = 1L;

    public Integer getClickId() {
        return clickId;
    }

    public void setClickId(Integer clickId) {
        this.clickId = clickId;
    }

    public Integer getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Integer deviceId) {
        this.deviceId = deviceId;
    }

    public Integer getClickTotal() {
        return clickTotal;
    }

    public void setClickTotal(Integer clickTotal) {
        this.clickTotal = clickTotal;
    }

    public Integer getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(Integer recordDate) {
        this.recordDate = recordDate;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", clickId=").append(clickId);
        sb.append(", deviceId=").append(deviceId);
        sb.append(", clickTotal=").append(clickTotal);
        sb.append(", recordDate=").append(recordDate);
        sb.append("]");
        return sb.toString();
    }
}