package com.yr.net.entity;

import org.apache.ignite.cache.query.annotations.QuerySqlField;

import java.io.Serializable;

public class DeviceInfo implements Serializable {

    @QuerySqlField
    private Long deviceId;

    /** 1.控制类GPS,2.传统类GPS */
    @QuerySqlField
    private Byte deviceType;
    /** 设备码 */
    @QuerySqlField
    private String equipmentSn;

    /** 组织id */
    @QuerySqlField
    private Long groupId;

    /** 组织名称 */
    @QuerySqlField
    private String groupName;

    /** 设备版本 */
    @QuerySqlField
    private String deviceVersion;

    /** sim卡号 */
    @QuerySqlField
    private String simNo;

    /** 1.未绑定,2.已绑定 */
    @QuerySqlField
    private Byte bindingStatus;

    /** 1.离线 2.在线 */
    @QuerySqlField
    private Byte onlineStatus;

    /** 绑定时间 */
    @QuerySqlField
    private String bindingTime;

    /** 设备名称 */
    @QuerySqlField
    private String equipmentName;

    /** 设备描述 */
    @QuerySqlField
    private String equipmentDesc;

    /** 激活标志 2激活，1 未激活 */
    @QuerySqlField
    private Byte actived;

    /** 最后在线时间 */
    @QuerySqlField
    private Long lastOnlineTime;

    /** 创建时间 */
    @QuerySqlField
    private Long createTime;

    /** 更新时间 */
    @QuerySqlField
    private Long updateTime;

    /** 创建人id */
    @QuerySqlField
    private Long createById;

    /** 创建人名称 */
    @QuerySqlField
    private String createByName;

    /** 删除标志 1 删除，0 未删除 */
    @QuerySqlField
    private Byte state;

    /** 是否启用 1启用，0禁用 */
    @QuerySqlField
    private Byte enabled;

    /** 备注 */
    @QuerySqlField
    private String remark;

    private static final long serialVersionUID = 1L;

    public DeviceInfo(Long deviceId, Byte deviceType,String equipmentSn,Long groupId, String groupName, String deviceVersion, String simNo, Byte bindingStatus, Byte onlineStatus, String bindingTime, String equipmentName, String equipmentDesc, Byte actived, Long lastOnlineTime, Long createTime, Long updateTime, Long createById, String createByName, Byte state, Byte enabled, String remark) {
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.equipmentSn = equipmentSn;
        this.groupId = groupId;
        this.groupName = groupName;
        this.deviceVersion = deviceVersion;
        this.simNo = simNo;
        this.bindingStatus = bindingStatus;
        this.onlineStatus = onlineStatus;
        this.bindingTime = bindingTime;
        this.equipmentName = equipmentName;
        this.equipmentDesc = equipmentDesc;
        this.actived = actived;
        this.lastOnlineTime = lastOnlineTime;
        this.createTime = createTime;
        this.updateTime = updateTime;
        this.createById = createById;
        this.createByName = createByName;
        this.state = state;
        this.enabled = enabled;
        this.remark = remark;
    }

    public DeviceInfo(){

    }

    public DeviceInfo(Long deviceId, Byte deviceType,String equipmentSn){
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        this.equipmentSn = equipmentSn;
    }

    public String getEquipmentSn() {
        return equipmentSn;
    }

    public void setEquipmentSn(String equipmentSn) {
        this.equipmentSn = equipmentSn;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName == null ? null : groupName.trim();
    }

    public String getDeviceVersion() {
        return deviceVersion;
    }

    public void setDeviceVersion(String deviceVersion) {
        this.deviceVersion = deviceVersion == null ? null : deviceVersion.trim();
    }

    public String getSimNo() {
        return simNo;
    }

    public void setSimNo(String simNo) {
        this.simNo = simNo == null ? null : simNo.trim();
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

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName == null ? null : equipmentName.trim();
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

    public Long getLastOnlineTime() {
        return lastOnlineTime;
    }

    public void setLastOnlineTime(Long lastOnlineTime) {
        this.lastOnlineTime = lastOnlineTime == null ? null : lastOnlineTime;
    }

    public Long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Long createTime) {
        this.createTime = createTime == null ? null : createTime;
    }

    public Long getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Long updateTime) {
        this.updateTime = updateTime == null ? null : updateTime;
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

    public Byte getState() {
        return state;
    }

    public void setState(Byte state) {
        this.state = state;
    }

    public Byte getEnabled() {
        return enabled;
    }

    public void setEnabled(Byte enabled) {
        this.enabled = enabled;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", groupId=").append(groupId);
        sb.append(", groupName=").append(groupName);
        sb.append(", deviceVersion=").append(deviceVersion);
        sb.append(", simNo=").append(simNo);
        sb.append(", bindingStatus=").append(bindingStatus);
        sb.append(", onlineStatus=").append(onlineStatus);
        sb.append(", bindingTime=").append(bindingTime);
        sb.append(", equipmentName=").append(equipmentName);
        sb.append(", equipmentDesc=").append(equipmentDesc);
        sb.append(", actived=").append(actived);
        sb.append(", lastOnlineTime=").append(lastOnlineTime);
        sb.append(", createTime=").append(createTime);
        sb.append(", updateTime=").append(updateTime);
        sb.append(", createById=").append(createById);
        sb.append(", createByName=").append(createByName);
        sb.append(", state=").append(state);
        sb.append(", enabled=").append(enabled);
        sb.append(", remark=").append(remark);
        sb.append("]");
        return sb.toString();
    }

    public Long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(Long deviceId) {
        this.deviceId = deviceId;
    }

    public Byte getDeviceType() {
        return deviceType;
    }

    public void setDeviceType(Byte deviceType) {
        this.deviceType = deviceType;
    }
}