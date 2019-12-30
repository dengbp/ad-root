package com.yr.net.ad.model;

import java.io.Serializable;

public class DeviceInfo implements Serializable {
    private Long id;

    private Byte bindingStatus;

    private Byte onlineStatus;

    private String bindingTime;

    private String shopName;

    private String shopAddress;

    private String deviceVersion;

    private String equipmentDesc;

    private Byte actived;

    private String lastOnlineTime;

    private String createTime;

    private String updateTime;

    private Long createById;

    private String createByName;

    private Byte status;

    private Byte enabled;

    private String qrcodeName;

    private String macAdd;

    private String version;

    private String remark;

    private String wifiNameUse;

    private String wifiNameUsePassword;

    private String wifiNameCanuseeOne;

    private String wifiNameCanuseePasswordOne;

    private String wifiNameCanuseeTwo;

    private String wifiNameCanuseePasswordTwo;

    private String shopCode;

    private String tip;

    private String appVersion;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Byte getBindingStatus() {
        return bindingStatus;
    }

    public void setBindingStatus(Byte bindingStatus) {
        this.bindingStatus = bindingStatus;
    }

    public Byte getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(Byte onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public String getBindingTime() {
        return bindingTime;
    }

    public void setBindingTime(String bindingTime) {
        this.bindingTime = bindingTime == null ? null : bindingTime.trim();
    }

    public String getShopName() {
        return shopName;
    }

    public void setShopName(String shopName) {
        this.shopName = shopName == null ? null : shopName.trim();
    }

    public String getShopAddress() {
        return shopAddress;
    }

    public void setShopAddress(String shopAddress) {
        this.shopAddress = shopAddress == null ? null : shopAddress.trim();
    }

    public String getDeviceVersion() {
        return deviceVersion;
    }

    public void setDeviceVersion(String deviceVersion) {
        this.deviceVersion = deviceVersion == null ? null : deviceVersion.trim();
    }

    public String getEquipmentDesc() {
        return equipmentDesc;
    }

    public void setEquipmentDesc(String equipmentDesc) {
        this.equipmentDesc = equipmentDesc == null ? null : equipmentDesc.trim();
    }

    public Byte getActived() {
        return actived;
    }

    public void setActived(Byte actived) {
        this.actived = actived;
    }

    public String getLastOnlineTime() {
        return lastOnlineTime;
    }

    public void setLastOnlineTime(String lastOnlineTime) {
        this.lastOnlineTime = lastOnlineTime == null ? null : lastOnlineTime.trim();
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime == null ? null : createTime.trim();
    }

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime == null ? null : updateTime.trim();
    }

    public Long getCreateById() {
        return createById;
    }

    public void setCreateById(Long createById) {
        this.createById = createById;
    }

    public String getCreateByName() {
        return createByName;
    }

    public void setCreateByName(String createByName) {
        this.createByName = createByName == null ? null : createByName.trim();
    }

    public Byte getStatus() {
        return status;
    }

    public void setStatus(Byte status) {
        this.status = status;
    }

    public Byte getEnabled() {
        return enabled;
    }

    public void setEnabled(Byte enabled) {
        this.enabled = enabled;
    }

    public String getQrcodeName() {
        return qrcodeName;
    }

    public void setQrcodeName(String qrcodeName) {
        this.qrcodeName = qrcodeName == null ? null : qrcodeName.trim();
    }

    public String getMacAdd() {
        return macAdd;
    }

    public void setMacAdd(String macAdd) {
        this.macAdd = macAdd == null ? null : macAdd.trim();
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version == null ? null : version.trim();
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    public String getWifiNameUse() {
        return wifiNameUse;
    }

    public void setWifiNameUse(String wifiNameUse) {
        this.wifiNameUse = wifiNameUse == null ? null : wifiNameUse.trim();
    }

    public String getWifiNameUsePassword() {
        return wifiNameUsePassword;
    }

    public void setWifiNameUsePassword(String wifiNameUsePassword) {
        this.wifiNameUsePassword = wifiNameUsePassword == null ? null : wifiNameUsePassword.trim();
    }

    public String getWifiNameCanuseeOne() {
        return wifiNameCanuseeOne;
    }

    public void setWifiNameCanuseeOne(String wifiNameCanuseeOne) {
        this.wifiNameCanuseeOne = wifiNameCanuseeOne == null ? null : wifiNameCanuseeOne.trim();
    }

    public String getWifiNameCanuseePasswordOne() {
        return wifiNameCanuseePasswordOne;
    }

    public void setWifiNameCanuseePasswordOne(String wifiNameCanuseePasswordOne) {
        this.wifiNameCanuseePasswordOne = wifiNameCanuseePasswordOne == null ? null : wifiNameCanuseePasswordOne.trim();
    }

    public String getWifiNameCanuseeTwo() {
        return wifiNameCanuseeTwo;
    }

    public void setWifiNameCanuseeTwo(String wifiNameCanuseeTwo) {
        this.wifiNameCanuseeTwo = wifiNameCanuseeTwo == null ? null : wifiNameCanuseeTwo.trim();
    }

    public String getWifiNameCanuseePasswordTwo() {
        return wifiNameCanuseePasswordTwo;
    }

    public void setWifiNameCanuseePasswordTwo(String wifiNameCanuseePasswordTwo) {
        this.wifiNameCanuseePasswordTwo = wifiNameCanuseePasswordTwo == null ? null : wifiNameCanuseePasswordTwo.trim();
    }

    public String getShopCode() {
        return shopCode;
    }

    public void setShopCode(String shopCode) {
        this.shopCode = shopCode == null ? null : shopCode.trim();
    }

    public String getTip() {
        return tip;
    }

    public void setTip(String tip) {
        this.tip = tip == null ? null : tip.trim();
    }

    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion == null ? null : appVersion.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", bindingStatus=").append(bindingStatus);
        sb.append(", onlineStatus=").append(onlineStatus);
        sb.append(", bindingTime=").append(bindingTime);
        sb.append(", shopName=").append(shopName);
        sb.append(", shopAddress=").append(shopAddress);
        sb.append(", deviceVersion=").append(deviceVersion);
        sb.append(", equipmentDesc=").append(equipmentDesc);
        sb.append(", actived=").append(actived);
        sb.append(", lastOnlineTime=").append(lastOnlineTime);
        sb.append(", createTime=").append(createTime);
        sb.append(", updateTime=").append(updateTime);
        sb.append(", createById=").append(createById);
        sb.append(", createByName=").append(createByName);
        sb.append(", status=").append(status);
        sb.append(", enabled=").append(enabled);
        sb.append(", qrcodeName=").append(qrcodeName);
        sb.append(", macAdd=").append(macAdd);
        sb.append(", version=").append(version);
        sb.append(", remark=").append(remark);
        sb.append(", wifiNameUse=").append(wifiNameUse);
        sb.append(", wifiNameUsePassword=").append(wifiNameUsePassword);
        sb.append(", wifiNameCanuseeOne=").append(wifiNameCanuseeOne);
        sb.append(", wifiNameCanuseePasswordOne=").append(wifiNameCanuseePasswordOne);
        sb.append(", wifiNameCanuseeTwo=").append(wifiNameCanuseeTwo);
        sb.append(", wifiNameCanuseePasswordTwo=").append(wifiNameCanuseePasswordTwo);
        sb.append(", shopCode=").append(shopCode);
        sb.append(", tip=").append(tip);
        sb.append(", appVersion=").append(appVersion);
        sb.append("]");
        return sb.toString();
    }
}