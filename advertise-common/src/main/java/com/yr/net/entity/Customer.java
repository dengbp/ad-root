package com.yr.net.entity;


import org.apache.ignite.cache.query.annotations.QuerySqlField;

import java.io.Serializable;

public class Customer implements Serializable {
    @QuerySqlField
    private Long id;

    @QuerySqlField
    private String phone;

    @QuerySqlField
    private String openId;

    @QuerySqlField
    private String userName;

    @QuerySqlField
    private String password;

    @QuerySqlField
    private String nickName;

    @QuerySqlField
    private Byte sex;

    @QuerySqlField
    private Integer age;

    @QuerySqlField
    private String city;

    @QuerySqlField
    private String country;

    @QuerySqlField
    private String province;

    @QuerySqlField
    private String headImgUrl;

    @QuerySqlField
    private String unionId;

    @QuerySqlField
    private String groupId;

    @QuerySqlField
    private Long onlineTime;

    @QuerySqlField
    private Long createTime;

    @QuerySqlField
    private Long updateTime;

    @QuerySqlField
    private Byte state;

    @QuerySqlField
    private Byte enabled;

    @QuerySqlField
    private Byte onlineStatus;

    @QuerySqlField
    private String remark;

    private static final long serialVersionUID = 1L;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone == null ? null : phone.trim();
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId == null ? null : openId.trim();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? null : userName.trim();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password == null ? null : password.trim();
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName == null ? null : nickName.trim();
    }

    public Byte getSex() {
        return sex;
    }

    public void setSex(Byte sex) {
        this.sex = sex;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city == null ? null : city.trim();
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country == null ? null : country.trim();
    }

    public String getProvince() {
        return province;
    }

    public void setProvince(String province) {
        this.province = province == null ? null : province.trim();
    }

    public String getHeadImgUrl() {
        return headImgUrl;
    }

    public void setHeadImgUrl(String headImgUrl) {
        this.headImgUrl = headImgUrl == null ? null : headImgUrl.trim();
    }

    public String getUnionId() {
        return unionId;
    }

    public void setUnionId(String unionId) {
        this.unionId = unionId == null ? null : unionId.trim();
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId == null ? null : groupId.trim();
    }

    public Long getOnlineTime() {
        return onlineTime;
    }

    public void setOnlineTime(Long onlineTime) {
        this.onlineTime = onlineTime;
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

    public Byte getOnlineStatus() {
        return onlineStatus;
    }

    public void setOnlineStatus(Byte onlineStatus) {
        this.onlineStatus = onlineStatus;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }

//    public String getRoleId() {
//        return roleId;
//    }
//
//    public void setRoleId(String roleId) {
//        this.roleId = roleId;
//    }
//
//    public String getRoleExpire() {
//        return roleExpire;
//    }
//
//    public void setRoleExpire(String roleExpire) {
//        this.roleExpire = roleExpire;
//    }
//
//    public String getRegionMenu() {
//        return regionMenu;
//    }
//
//    public void setRegionMenu(String regionMenu) {
//        this.regionMenu = regionMenu;
//    }
//
//    public String getRoleName() {
//        return roleName;
//    }
//
//    public void setRoleName(String roleName) {
//        this.roleName = roleName;
//    }
//
//    public String getCityName() {
//        return cityName;
//    }
//
//    public void setCityName(String cityName) {
//        this.cityName = cityName;
//    }
//
//    public String getProvinceName() {
//        return provinceName;
//    }
//
//    public void setProvinceName(String provinceName) {
//        this.provinceName = provinceName;
//    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", phone=").append(phone);
        sb.append(", openId=").append(openId);
        sb.append(", userName=").append(userName);
        sb.append(", password=").append(password);
        sb.append(", nickName=").append(nickName);
        sb.append(", sex=").append(sex);
        sb.append(", age=").append(age);
        sb.append(", city=").append(city);
//        sb.append(", cityName=").append(cityName);
        sb.append(", country=").append(country);
        sb.append(", province=").append(province);
//        sb.append(", provinceName=").append(provinceName);
        sb.append(", headImgUrl=").append(headImgUrl);
        sb.append(", unionId=").append(unionId);
        sb.append(", groupId=").append(groupId);
        sb.append(", lastOnlineTime=").append(onlineTime);
        sb.append(", createTime=").append(createTime);
        sb.append(", updateTime=").append(updateTime);
        sb.append(", state=").append(state);
        sb.append(", enabled=").append(enabled);
        sb.append(", onlineStatus=").append(onlineStatus);
        sb.append(", remark=").append(remark);
//        sb.append(", roleId=").append(roleId);
//        sb.append(", roleExpire=").append(roleExpire);
//        sb.append(", regionMenu=").append(regionMenu);
//        sb.append(", roleName=").append(roleName);
        sb.append("]");
        return sb.toString();
    }
}