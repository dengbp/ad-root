package com.yr.net.ad.model;

import java.util.ArrayList;
import java.util.List;

public class DeviceInfoCriteria {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public DeviceInfoCriteria() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andIdIsNull() {
            addCriterion("id is null");
            return (Criteria) this;
        }

        public Criteria andIdIsNotNull() {
            addCriterion("id is not null");
            return (Criteria) this;
        }

        public Criteria andIdEqualTo(Long value) {
            addCriterion("id =", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotEqualTo(Long value) {
            addCriterion("id <>", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThan(Long value) {
            addCriterion("id >", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdGreaterThanOrEqualTo(Long value) {
            addCriterion("id >=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThan(Long value) {
            addCriterion("id <", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdLessThanOrEqualTo(Long value) {
            addCriterion("id <=", value, "id");
            return (Criteria) this;
        }

        public Criteria andIdIn(List<Long> values) {
            addCriterion("id in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotIn(List<Long> values) {
            addCriterion("id not in", values, "id");
            return (Criteria) this;
        }

        public Criteria andIdBetween(Long value1, Long value2) {
            addCriterion("id between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andIdNotBetween(Long value1, Long value2) {
            addCriterion("id not between", value1, value2, "id");
            return (Criteria) this;
        }

        public Criteria andBindingStatusIsNull() {
            addCriterion("binding_status is null");
            return (Criteria) this;
        }

        public Criteria andBindingStatusIsNotNull() {
            addCriterion("binding_status is not null");
            return (Criteria) this;
        }

        public Criteria andBindingStatusEqualTo(Byte value) {
            addCriterion("binding_status =", value, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusNotEqualTo(Byte value) {
            addCriterion("binding_status <>", value, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusGreaterThan(Byte value) {
            addCriterion("binding_status >", value, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusGreaterThanOrEqualTo(Byte value) {
            addCriterion("binding_status >=", value, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusLessThan(Byte value) {
            addCriterion("binding_status <", value, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusLessThanOrEqualTo(Byte value) {
            addCriterion("binding_status <=", value, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusIn(List<Byte> values) {
            addCriterion("binding_status in", values, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusNotIn(List<Byte> values) {
            addCriterion("binding_status not in", values, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusBetween(Byte value1, Byte value2) {
            addCriterion("binding_status between", value1, value2, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andBindingStatusNotBetween(Byte value1, Byte value2) {
            addCriterion("binding_status not between", value1, value2, "bindingStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusIsNull() {
            addCriterion("online_status is null");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusIsNotNull() {
            addCriterion("online_status is not null");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusEqualTo(Byte value) {
            addCriterion("online_status =", value, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusNotEqualTo(Byte value) {
            addCriterion("online_status <>", value, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusGreaterThan(Byte value) {
            addCriterion("online_status >", value, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusGreaterThanOrEqualTo(Byte value) {
            addCriterion("online_status >=", value, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusLessThan(Byte value) {
            addCriterion("online_status <", value, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusLessThanOrEqualTo(Byte value) {
            addCriterion("online_status <=", value, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusIn(List<Byte> values) {
            addCriterion("online_status in", values, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusNotIn(List<Byte> values) {
            addCriterion("online_status not in", values, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusBetween(Byte value1, Byte value2) {
            addCriterion("online_status between", value1, value2, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andOnlineStatusNotBetween(Byte value1, Byte value2) {
            addCriterion("online_status not between", value1, value2, "onlineStatus");
            return (Criteria) this;
        }

        public Criteria andBindingTimeIsNull() {
            addCriterion("binding_time is null");
            return (Criteria) this;
        }

        public Criteria andBindingTimeIsNotNull() {
            addCriterion("binding_time is not null");
            return (Criteria) this;
        }

        public Criteria andBindingTimeEqualTo(String value) {
            addCriterion("binding_time =", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeNotEqualTo(String value) {
            addCriterion("binding_time <>", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeGreaterThan(String value) {
            addCriterion("binding_time >", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeGreaterThanOrEqualTo(String value) {
            addCriterion("binding_time >=", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeLessThan(String value) {
            addCriterion("binding_time <", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeLessThanOrEqualTo(String value) {
            addCriterion("binding_time <=", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeLike(String value) {
            addCriterion("binding_time like", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeNotLike(String value) {
            addCriterion("binding_time not like", value, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeIn(List<String> values) {
            addCriterion("binding_time in", values, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeNotIn(List<String> values) {
            addCriterion("binding_time not in", values, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeBetween(String value1, String value2) {
            addCriterion("binding_time between", value1, value2, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andBindingTimeNotBetween(String value1, String value2) {
            addCriterion("binding_time not between", value1, value2, "bindingTime");
            return (Criteria) this;
        }

        public Criteria andShopNameIsNull() {
            addCriterion("shop_name is null");
            return (Criteria) this;
        }

        public Criteria andShopNameIsNotNull() {
            addCriterion("shop_name is not null");
            return (Criteria) this;
        }

        public Criteria andShopNameEqualTo(String value) {
            addCriterion("shop_name =", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameNotEqualTo(String value) {
            addCriterion("shop_name <>", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameGreaterThan(String value) {
            addCriterion("shop_name >", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameGreaterThanOrEqualTo(String value) {
            addCriterion("shop_name >=", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameLessThan(String value) {
            addCriterion("shop_name <", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameLessThanOrEqualTo(String value) {
            addCriterion("shop_name <=", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameLike(String value) {
            addCriterion("shop_name like", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameNotLike(String value) {
            addCriterion("shop_name not like", value, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameIn(List<String> values) {
            addCriterion("shop_name in", values, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameNotIn(List<String> values) {
            addCriterion("shop_name not in", values, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameBetween(String value1, String value2) {
            addCriterion("shop_name between", value1, value2, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopNameNotBetween(String value1, String value2) {
            addCriterion("shop_name not between", value1, value2, "shopName");
            return (Criteria) this;
        }

        public Criteria andShopAddressIsNull() {
            addCriterion("shop_address is null");
            return (Criteria) this;
        }

        public Criteria andShopAddressIsNotNull() {
            addCriterion("shop_address is not null");
            return (Criteria) this;
        }

        public Criteria andShopAddressEqualTo(String value) {
            addCriterion("shop_address =", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressNotEqualTo(String value) {
            addCriterion("shop_address <>", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressGreaterThan(String value) {
            addCriterion("shop_address >", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressGreaterThanOrEqualTo(String value) {
            addCriterion("shop_address >=", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressLessThan(String value) {
            addCriterion("shop_address <", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressLessThanOrEqualTo(String value) {
            addCriterion("shop_address <=", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressLike(String value) {
            addCriterion("shop_address like", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressNotLike(String value) {
            addCriterion("shop_address not like", value, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressIn(List<String> values) {
            addCriterion("shop_address in", values, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressNotIn(List<String> values) {
            addCriterion("shop_address not in", values, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressBetween(String value1, String value2) {
            addCriterion("shop_address between", value1, value2, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andShopAddressNotBetween(String value1, String value2) {
            addCriterion("shop_address not between", value1, value2, "shopAddress");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionIsNull() {
            addCriterion("device_version is null");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionIsNotNull() {
            addCriterion("device_version is not null");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionEqualTo(String value) {
            addCriterion("device_version =", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionNotEqualTo(String value) {
            addCriterion("device_version <>", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionGreaterThan(String value) {
            addCriterion("device_version >", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionGreaterThanOrEqualTo(String value) {
            addCriterion("device_version >=", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionLessThan(String value) {
            addCriterion("device_version <", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionLessThanOrEqualTo(String value) {
            addCriterion("device_version <=", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionLike(String value) {
            addCriterion("device_version like", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionNotLike(String value) {
            addCriterion("device_version not like", value, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionIn(List<String> values) {
            addCriterion("device_version in", values, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionNotIn(List<String> values) {
            addCriterion("device_version not in", values, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionBetween(String value1, String value2) {
            addCriterion("device_version between", value1, value2, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionNotBetween(String value1, String value2) {
            addCriterion("device_version not between", value1, value2, "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescIsNull() {
            addCriterion("equipment_desc is null");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescIsNotNull() {
            addCriterion("equipment_desc is not null");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescEqualTo(String value) {
            addCriterion("equipment_desc =", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescNotEqualTo(String value) {
            addCriterion("equipment_desc <>", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescGreaterThan(String value) {
            addCriterion("equipment_desc >", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescGreaterThanOrEqualTo(String value) {
            addCriterion("equipment_desc >=", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescLessThan(String value) {
            addCriterion("equipment_desc <", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescLessThanOrEqualTo(String value) {
            addCriterion("equipment_desc <=", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescLike(String value) {
            addCriterion("equipment_desc like", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescNotLike(String value) {
            addCriterion("equipment_desc not like", value, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescIn(List<String> values) {
            addCriterion("equipment_desc in", values, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescNotIn(List<String> values) {
            addCriterion("equipment_desc not in", values, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescBetween(String value1, String value2) {
            addCriterion("equipment_desc between", value1, value2, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescNotBetween(String value1, String value2) {
            addCriterion("equipment_desc not between", value1, value2, "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andActivedIsNull() {
            addCriterion("actived is null");
            return (Criteria) this;
        }

        public Criteria andActivedIsNotNull() {
            addCriterion("actived is not null");
            return (Criteria) this;
        }

        public Criteria andActivedEqualTo(Byte value) {
            addCriterion("actived =", value, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedNotEqualTo(Byte value) {
            addCriterion("actived <>", value, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedGreaterThan(Byte value) {
            addCriterion("actived >", value, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedGreaterThanOrEqualTo(Byte value) {
            addCriterion("actived >=", value, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedLessThan(Byte value) {
            addCriterion("actived <", value, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedLessThanOrEqualTo(Byte value) {
            addCriterion("actived <=", value, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedIn(List<Byte> values) {
            addCriterion("actived in", values, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedNotIn(List<Byte> values) {
            addCriterion("actived not in", values, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedBetween(Byte value1, Byte value2) {
            addCriterion("actived between", value1, value2, "actived");
            return (Criteria) this;
        }

        public Criteria andActivedNotBetween(Byte value1, Byte value2) {
            addCriterion("actived not between", value1, value2, "actived");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeIsNull() {
            addCriterion("last_online_time is null");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeIsNotNull() {
            addCriterion("last_online_time is not null");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeEqualTo(String value) {
            addCriterion("last_online_time =", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeNotEqualTo(String value) {
            addCriterion("last_online_time <>", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeGreaterThan(String value) {
            addCriterion("last_online_time >", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeGreaterThanOrEqualTo(String value) {
            addCriterion("last_online_time >=", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeLessThan(String value) {
            addCriterion("last_online_time <", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeLessThanOrEqualTo(String value) {
            addCriterion("last_online_time <=", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeLike(String value) {
            addCriterion("last_online_time like", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeNotLike(String value) {
            addCriterion("last_online_time not like", value, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeIn(List<String> values) {
            addCriterion("last_online_time in", values, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeNotIn(List<String> values) {
            addCriterion("last_online_time not in", values, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeBetween(String value1, String value2) {
            addCriterion("last_online_time between", value1, value2, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeNotBetween(String value1, String value2) {
            addCriterion("last_online_time not between", value1, value2, "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNull() {
            addCriterion("create_time is null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIsNotNull() {
            addCriterion("create_time is not null");
            return (Criteria) this;
        }

        public Criteria andCreateTimeEqualTo(String value) {
            addCriterion("create_time =", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotEqualTo(String value) {
            addCriterion("create_time <>", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThan(String value) {
            addCriterion("create_time >", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeGreaterThanOrEqualTo(String value) {
            addCriterion("create_time >=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThan(String value) {
            addCriterion("create_time <", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLessThanOrEqualTo(String value) {
            addCriterion("create_time <=", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLike(String value) {
            addCriterion("create_time like", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotLike(String value) {
            addCriterion("create_time not like", value, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeIn(List<String> values) {
            addCriterion("create_time in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotIn(List<String> values) {
            addCriterion("create_time not in", values, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeBetween(String value1, String value2) {
            addCriterion("create_time between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeNotBetween(String value1, String value2) {
            addCriterion("create_time not between", value1, value2, "createTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIsNull() {
            addCriterion("update_time is null");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIsNotNull() {
            addCriterion("update_time is not null");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeEqualTo(String value) {
            addCriterion("update_time =", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotEqualTo(String value) {
            addCriterion("update_time <>", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeGreaterThan(String value) {
            addCriterion("update_time >", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeGreaterThanOrEqualTo(String value) {
            addCriterion("update_time >=", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLessThan(String value) {
            addCriterion("update_time <", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLessThanOrEqualTo(String value) {
            addCriterion("update_time <=", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLike(String value) {
            addCriterion("update_time like", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotLike(String value) {
            addCriterion("update_time not like", value, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeIn(List<String> values) {
            addCriterion("update_time in", values, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotIn(List<String> values) {
            addCriterion("update_time not in", values, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeBetween(String value1, String value2) {
            addCriterion("update_time between", value1, value2, "updateTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeNotBetween(String value1, String value2) {
            addCriterion("update_time not between", value1, value2, "updateTime");
            return (Criteria) this;
        }

        public Criteria andCreateByIdIsNull() {
            addCriterion("create_by_id is null");
            return (Criteria) this;
        }

        public Criteria andCreateByIdIsNotNull() {
            addCriterion("create_by_id is not null");
            return (Criteria) this;
        }

        public Criteria andCreateByIdEqualTo(Long value) {
            addCriterion("create_by_id =", value, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdNotEqualTo(Long value) {
            addCriterion("create_by_id <>", value, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdGreaterThan(Long value) {
            addCriterion("create_by_id >", value, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdGreaterThanOrEqualTo(Long value) {
            addCriterion("create_by_id >=", value, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdLessThan(Long value) {
            addCriterion("create_by_id <", value, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdLessThanOrEqualTo(Long value) {
            addCriterion("create_by_id <=", value, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdIn(List<Long> values) {
            addCriterion("create_by_id in", values, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdNotIn(List<Long> values) {
            addCriterion("create_by_id not in", values, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdBetween(Long value1, Long value2) {
            addCriterion("create_by_id between", value1, value2, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByIdNotBetween(Long value1, Long value2) {
            addCriterion("create_by_id not between", value1, value2, "createById");
            return (Criteria) this;
        }

        public Criteria andCreateByNameIsNull() {
            addCriterion("create_by_name is null");
            return (Criteria) this;
        }

        public Criteria andCreateByNameIsNotNull() {
            addCriterion("create_by_name is not null");
            return (Criteria) this;
        }

        public Criteria andCreateByNameEqualTo(String value) {
            addCriterion("create_by_name =", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameNotEqualTo(String value) {
            addCriterion("create_by_name <>", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameGreaterThan(String value) {
            addCriterion("create_by_name >", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameGreaterThanOrEqualTo(String value) {
            addCriterion("create_by_name >=", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameLessThan(String value) {
            addCriterion("create_by_name <", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameLessThanOrEqualTo(String value) {
            addCriterion("create_by_name <=", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameLike(String value) {
            addCriterion("create_by_name like", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameNotLike(String value) {
            addCriterion("create_by_name not like", value, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameIn(List<String> values) {
            addCriterion("create_by_name in", values, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameNotIn(List<String> values) {
            addCriterion("create_by_name not in", values, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameBetween(String value1, String value2) {
            addCriterion("create_by_name between", value1, value2, "createByName");
            return (Criteria) this;
        }

        public Criteria andCreateByNameNotBetween(String value1, String value2) {
            addCriterion("create_by_name not between", value1, value2, "createByName");
            return (Criteria) this;
        }

        public Criteria andStatusIsNull() {
            addCriterion("status is null");
            return (Criteria) this;
        }

        public Criteria andStatusIsNotNull() {
            addCriterion("status is not null");
            return (Criteria) this;
        }

        public Criteria andStatusEqualTo(Byte value) {
            addCriterion("status =", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotEqualTo(Byte value) {
            addCriterion("status <>", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusGreaterThan(Byte value) {
            addCriterion("status >", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusGreaterThanOrEqualTo(Byte value) {
            addCriterion("status >=", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLessThan(Byte value) {
            addCriterion("status <", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusLessThanOrEqualTo(Byte value) {
            addCriterion("status <=", value, "status");
            return (Criteria) this;
        }

        public Criteria andStatusIn(List<Byte> values) {
            addCriterion("status in", values, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotIn(List<Byte> values) {
            addCriterion("status not in", values, "status");
            return (Criteria) this;
        }

        public Criteria andStatusBetween(Byte value1, Byte value2) {
            addCriterion("status between", value1, value2, "status");
            return (Criteria) this;
        }

        public Criteria andStatusNotBetween(Byte value1, Byte value2) {
            addCriterion("status not between", value1, value2, "status");
            return (Criteria) this;
        }

        public Criteria andEnabledIsNull() {
            addCriterion("enabled is null");
            return (Criteria) this;
        }

        public Criteria andEnabledIsNotNull() {
            addCriterion("enabled is not null");
            return (Criteria) this;
        }

        public Criteria andEnabledEqualTo(Byte value) {
            addCriterion("enabled =", value, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledNotEqualTo(Byte value) {
            addCriterion("enabled <>", value, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledGreaterThan(Byte value) {
            addCriterion("enabled >", value, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledGreaterThanOrEqualTo(Byte value) {
            addCriterion("enabled >=", value, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledLessThan(Byte value) {
            addCriterion("enabled <", value, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledLessThanOrEqualTo(Byte value) {
            addCriterion("enabled <=", value, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledIn(List<Byte> values) {
            addCriterion("enabled in", values, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledNotIn(List<Byte> values) {
            addCriterion("enabled not in", values, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledBetween(Byte value1, Byte value2) {
            addCriterion("enabled between", value1, value2, "enabled");
            return (Criteria) this;
        }

        public Criteria andEnabledNotBetween(Byte value1, Byte value2) {
            addCriterion("enabled not between", value1, value2, "enabled");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameIsNull() {
            addCriterion("QRcode_name is null");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameIsNotNull() {
            addCriterion("QRcode_name is not null");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameEqualTo(String value) {
            addCriterion("QRcode_name =", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameNotEqualTo(String value) {
            addCriterion("QRcode_name <>", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameGreaterThan(String value) {
            addCriterion("QRcode_name >", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameGreaterThanOrEqualTo(String value) {
            addCriterion("QRcode_name >=", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameLessThan(String value) {
            addCriterion("QRcode_name <", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameLessThanOrEqualTo(String value) {
            addCriterion("QRcode_name <=", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameLike(String value) {
            addCriterion("QRcode_name like", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameNotLike(String value) {
            addCriterion("QRcode_name not like", value, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameIn(List<String> values) {
            addCriterion("QRcode_name in", values, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameNotIn(List<String> values) {
            addCriterion("QRcode_name not in", values, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameBetween(String value1, String value2) {
            addCriterion("QRcode_name between", value1, value2, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameNotBetween(String value1, String value2) {
            addCriterion("QRcode_name not between", value1, value2, "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andMacAddIsNull() {
            addCriterion("mac_add is null");
            return (Criteria) this;
        }

        public Criteria andMacAddIsNotNull() {
            addCriterion("mac_add is not null");
            return (Criteria) this;
        }

        public Criteria andMacAddEqualTo(String value) {
            addCriterion("mac_add =", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddNotEqualTo(String value) {
            addCriterion("mac_add <>", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddGreaterThan(String value) {
            addCriterion("mac_add >", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddGreaterThanOrEqualTo(String value) {
            addCriterion("mac_add >=", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddLessThan(String value) {
            addCriterion("mac_add <", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddLessThanOrEqualTo(String value) {
            addCriterion("mac_add <=", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddLike(String value) {
            addCriterion("mac_add like", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddNotLike(String value) {
            addCriterion("mac_add not like", value, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddIn(List<String> values) {
            addCriterion("mac_add in", values, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddNotIn(List<String> values) {
            addCriterion("mac_add not in", values, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddBetween(String value1, String value2) {
            addCriterion("mac_add between", value1, value2, "macAdd");
            return (Criteria) this;
        }

        public Criteria andMacAddNotBetween(String value1, String value2) {
            addCriterion("mac_add not between", value1, value2, "macAdd");
            return (Criteria) this;
        }

        public Criteria andVersionIsNull() {
            addCriterion("version is null");
            return (Criteria) this;
        }

        public Criteria andVersionIsNotNull() {
            addCriterion("version is not null");
            return (Criteria) this;
        }

        public Criteria andVersionEqualTo(String value) {
            addCriterion("version =", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionNotEqualTo(String value) {
            addCriterion("version <>", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionGreaterThan(String value) {
            addCriterion("version >", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionGreaterThanOrEqualTo(String value) {
            addCriterion("version >=", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionLessThan(String value) {
            addCriterion("version <", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionLessThanOrEqualTo(String value) {
            addCriterion("version <=", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionLike(String value) {
            addCriterion("version like", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionNotLike(String value) {
            addCriterion("version not like", value, "version");
            return (Criteria) this;
        }

        public Criteria andVersionIn(List<String> values) {
            addCriterion("version in", values, "version");
            return (Criteria) this;
        }

        public Criteria andVersionNotIn(List<String> values) {
            addCriterion("version not in", values, "version");
            return (Criteria) this;
        }

        public Criteria andVersionBetween(String value1, String value2) {
            addCriterion("version between", value1, value2, "version");
            return (Criteria) this;
        }

        public Criteria andVersionNotBetween(String value1, String value2) {
            addCriterion("version not between", value1, value2, "version");
            return (Criteria) this;
        }

        public Criteria andRemarkIsNull() {
            addCriterion("remark is null");
            return (Criteria) this;
        }

        public Criteria andRemarkIsNotNull() {
            addCriterion("remark is not null");
            return (Criteria) this;
        }

        public Criteria andRemarkEqualTo(String value) {
            addCriterion("remark =", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotEqualTo(String value) {
            addCriterion("remark <>", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkGreaterThan(String value) {
            addCriterion("remark >", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkGreaterThanOrEqualTo(String value) {
            addCriterion("remark >=", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLessThan(String value) {
            addCriterion("remark <", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLessThanOrEqualTo(String value) {
            addCriterion("remark <=", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLike(String value) {
            addCriterion("remark like", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotLike(String value) {
            addCriterion("remark not like", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkIn(List<String> values) {
            addCriterion("remark in", values, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotIn(List<String> values) {
            addCriterion("remark not in", values, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkBetween(String value1, String value2) {
            addCriterion("remark between", value1, value2, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotBetween(String value1, String value2) {
            addCriterion("remark not between", value1, value2, "remark");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseIsNull() {
            addCriterion("wifi_name_use is null");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseIsNotNull() {
            addCriterion("wifi_name_use is not null");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseEqualTo(String value) {
            addCriterion("wifi_name_use =", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseNotEqualTo(String value) {
            addCriterion("wifi_name_use <>", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseGreaterThan(String value) {
            addCriterion("wifi_name_use >", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseGreaterThanOrEqualTo(String value) {
            addCriterion("wifi_name_use >=", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseLessThan(String value) {
            addCriterion("wifi_name_use <", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseLessThanOrEqualTo(String value) {
            addCriterion("wifi_name_use <=", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseLike(String value) {
            addCriterion("wifi_name_use like", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseNotLike(String value) {
            addCriterion("wifi_name_use not like", value, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseIn(List<String> values) {
            addCriterion("wifi_name_use in", values, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseNotIn(List<String> values) {
            addCriterion("wifi_name_use not in", values, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseBetween(String value1, String value2) {
            addCriterion("wifi_name_use between", value1, value2, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseNotBetween(String value1, String value2) {
            addCriterion("wifi_name_use not between", value1, value2, "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordIsNull() {
            addCriterion("wifi_name_use_password is null");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordIsNotNull() {
            addCriterion("wifi_name_use_password is not null");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordEqualTo(String value) {
            addCriterion("wifi_name_use_password =", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordNotEqualTo(String value) {
            addCriterion("wifi_name_use_password <>", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordGreaterThan(String value) {
            addCriterion("wifi_name_use_password >", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordGreaterThanOrEqualTo(String value) {
            addCriterion("wifi_name_use_password >=", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordLessThan(String value) {
            addCriterion("wifi_name_use_password <", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordLessThanOrEqualTo(String value) {
            addCriterion("wifi_name_use_password <=", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordLike(String value) {
            addCriterion("wifi_name_use_password like", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordNotLike(String value) {
            addCriterion("wifi_name_use_password not like", value, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordIn(List<String> values) {
            addCriterion("wifi_name_use_password in", values, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordNotIn(List<String> values) {
            addCriterion("wifi_name_use_password not in", values, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordBetween(String value1, String value2) {
            addCriterion("wifi_name_use_password between", value1, value2, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordNotBetween(String value1, String value2) {
            addCriterion("wifi_name_use_password not between", value1, value2, "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneIsNull() {
            addCriterion("wifi_name_canusee_one is null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneIsNotNull() {
            addCriterion("wifi_name_canusee_one is not null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneEqualTo(String value) {
            addCriterion("wifi_name_canusee_one =", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneNotEqualTo(String value) {
            addCriterion("wifi_name_canusee_one <>", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneGreaterThan(String value) {
            addCriterion("wifi_name_canusee_one >", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneGreaterThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_one >=", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneLessThan(String value) {
            addCriterion("wifi_name_canusee_one <", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneLessThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_one <=", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneLike(String value) {
            addCriterion("wifi_name_canusee_one like", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneNotLike(String value) {
            addCriterion("wifi_name_canusee_one not like", value, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneIn(List<String> values) {
            addCriterion("wifi_name_canusee_one in", values, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneNotIn(List<String> values) {
            addCriterion("wifi_name_canusee_one not in", values, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_one between", value1, value2, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneNotBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_one not between", value1, value2, "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneIsNull() {
            addCriterion("wifi_name_canusee_password_one is null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneIsNotNull() {
            addCriterion("wifi_name_canusee_password_one is not null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_one =", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneNotEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_one <>", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneGreaterThan(String value) {
            addCriterion("wifi_name_canusee_password_one >", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneGreaterThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_one >=", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneLessThan(String value) {
            addCriterion("wifi_name_canusee_password_one <", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneLessThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_one <=", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneLike(String value) {
            addCriterion("wifi_name_canusee_password_one like", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneNotLike(String value) {
            addCriterion("wifi_name_canusee_password_one not like", value, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneIn(List<String> values) {
            addCriterion("wifi_name_canusee_password_one in", values, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneNotIn(List<String> values) {
            addCriterion("wifi_name_canusee_password_one not in", values, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_password_one between", value1, value2, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneNotBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_password_one not between", value1, value2, "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoIsNull() {
            addCriterion("wifi_name_canusee_two is null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoIsNotNull() {
            addCriterion("wifi_name_canusee_two is not null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoEqualTo(String value) {
            addCriterion("wifi_name_canusee_two =", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoNotEqualTo(String value) {
            addCriterion("wifi_name_canusee_two <>", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoGreaterThan(String value) {
            addCriterion("wifi_name_canusee_two >", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoGreaterThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_two >=", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoLessThan(String value) {
            addCriterion("wifi_name_canusee_two <", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoLessThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_two <=", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoLike(String value) {
            addCriterion("wifi_name_canusee_two like", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoNotLike(String value) {
            addCriterion("wifi_name_canusee_two not like", value, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoIn(List<String> values) {
            addCriterion("wifi_name_canusee_two in", values, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoNotIn(List<String> values) {
            addCriterion("wifi_name_canusee_two not in", values, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_two between", value1, value2, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoNotBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_two not between", value1, value2, "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoIsNull() {
            addCriterion("wifi_name_canusee_password_two is null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoIsNotNull() {
            addCriterion("wifi_name_canusee_password_two is not null");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_two =", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoNotEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_two <>", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoGreaterThan(String value) {
            addCriterion("wifi_name_canusee_password_two >", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoGreaterThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_two >=", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoLessThan(String value) {
            addCriterion("wifi_name_canusee_password_two <", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoLessThanOrEqualTo(String value) {
            addCriterion("wifi_name_canusee_password_two <=", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoLike(String value) {
            addCriterion("wifi_name_canusee_password_two like", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoNotLike(String value) {
            addCriterion("wifi_name_canusee_password_two not like", value, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoIn(List<String> values) {
            addCriterion("wifi_name_canusee_password_two in", values, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoNotIn(List<String> values) {
            addCriterion("wifi_name_canusee_password_two not in", values, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_password_two between", value1, value2, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoNotBetween(String value1, String value2) {
            addCriterion("wifi_name_canusee_password_two not between", value1, value2, "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andShopCodeIsNull() {
            addCriterion("shop_code is null");
            return (Criteria) this;
        }

        public Criteria andShopCodeIsNotNull() {
            addCriterion("shop_code is not null");
            return (Criteria) this;
        }

        public Criteria andShopCodeEqualTo(String value) {
            addCriterion("shop_code =", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeNotEqualTo(String value) {
            addCriterion("shop_code <>", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeGreaterThan(String value) {
            addCriterion("shop_code >", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeGreaterThanOrEqualTo(String value) {
            addCriterion("shop_code >=", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeLessThan(String value) {
            addCriterion("shop_code <", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeLessThanOrEqualTo(String value) {
            addCriterion("shop_code <=", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeLike(String value) {
            addCriterion("shop_code like", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeNotLike(String value) {
            addCriterion("shop_code not like", value, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeIn(List<String> values) {
            addCriterion("shop_code in", values, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeNotIn(List<String> values) {
            addCriterion("shop_code not in", values, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeBetween(String value1, String value2) {
            addCriterion("shop_code between", value1, value2, "shopCode");
            return (Criteria) this;
        }

        public Criteria andShopCodeNotBetween(String value1, String value2) {
            addCriterion("shop_code not between", value1, value2, "shopCode");
            return (Criteria) this;
        }

        public Criteria andTipIsNull() {
            addCriterion("tip is null");
            return (Criteria) this;
        }

        public Criteria andTipIsNotNull() {
            addCriterion("tip is not null");
            return (Criteria) this;
        }

        public Criteria andTipEqualTo(String value) {
            addCriterion("tip =", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipNotEqualTo(String value) {
            addCriterion("tip <>", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipGreaterThan(String value) {
            addCriterion("tip >", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipGreaterThanOrEqualTo(String value) {
            addCriterion("tip >=", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipLessThan(String value) {
            addCriterion("tip <", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipLessThanOrEqualTo(String value) {
            addCriterion("tip <=", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipLike(String value) {
            addCriterion("tip like", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipNotLike(String value) {
            addCriterion("tip not like", value, "tip");
            return (Criteria) this;
        }

        public Criteria andTipIn(List<String> values) {
            addCriterion("tip in", values, "tip");
            return (Criteria) this;
        }

        public Criteria andTipNotIn(List<String> values) {
            addCriterion("tip not in", values, "tip");
            return (Criteria) this;
        }

        public Criteria andTipBetween(String value1, String value2) {
            addCriterion("tip between", value1, value2, "tip");
            return (Criteria) this;
        }

        public Criteria andTipNotBetween(String value1, String value2) {
            addCriterion("tip not between", value1, value2, "tip");
            return (Criteria) this;
        }

        public Criteria andAppVersionIsNull() {
            addCriterion("app_version is null");
            return (Criteria) this;
        }

        public Criteria andAppVersionIsNotNull() {
            addCriterion("app_version is not null");
            return (Criteria) this;
        }

        public Criteria andAppVersionEqualTo(String value) {
            addCriterion("app_version =", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionNotEqualTo(String value) {
            addCriterion("app_version <>", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionGreaterThan(String value) {
            addCriterion("app_version >", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionGreaterThanOrEqualTo(String value) {
            addCriterion("app_version >=", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionLessThan(String value) {
            addCriterion("app_version <", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionLessThanOrEqualTo(String value) {
            addCriterion("app_version <=", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionLike(String value) {
            addCriterion("app_version like", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionNotLike(String value) {
            addCriterion("app_version not like", value, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionIn(List<String> values) {
            addCriterion("app_version in", values, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionNotIn(List<String> values) {
            addCriterion("app_version not in", values, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionBetween(String value1, String value2) {
            addCriterion("app_version between", value1, value2, "appVersion");
            return (Criteria) this;
        }

        public Criteria andAppVersionNotBetween(String value1, String value2) {
            addCriterion("app_version not between", value1, value2, "appVersion");
            return (Criteria) this;
        }

        public Criteria andBindingTimeLikeInsensitive(String value) {
            addCriterion("upper(binding_time) like", value.toUpperCase(), "bindingTime");
            return (Criteria) this;
        }

        public Criteria andShopNameLikeInsensitive(String value) {
            addCriterion("upper(shop_name) like", value.toUpperCase(), "shopName");
            return (Criteria) this;
        }

        public Criteria andShopAddressLikeInsensitive(String value) {
            addCriterion("upper(shop_address) like", value.toUpperCase(), "shopAddress");
            return (Criteria) this;
        }

        public Criteria andDeviceVersionLikeInsensitive(String value) {
            addCriterion("upper(device_version) like", value.toUpperCase(), "deviceVersion");
            return (Criteria) this;
        }

        public Criteria andEquipmentDescLikeInsensitive(String value) {
            addCriterion("upper(equipment_desc) like", value.toUpperCase(), "equipmentDesc");
            return (Criteria) this;
        }

        public Criteria andLastOnlineTimeLikeInsensitive(String value) {
            addCriterion("upper(last_online_time) like", value.toUpperCase(), "lastOnlineTime");
            return (Criteria) this;
        }

        public Criteria andCreateTimeLikeInsensitive(String value) {
            addCriterion("upper(create_time) like", value.toUpperCase(), "createTime");
            return (Criteria) this;
        }

        public Criteria andUpdateTimeLikeInsensitive(String value) {
            addCriterion("upper(update_time) like", value.toUpperCase(), "updateTime");
            return (Criteria) this;
        }

        public Criteria andCreateByNameLikeInsensitive(String value) {
            addCriterion("upper(create_by_name) like", value.toUpperCase(), "createByName");
            return (Criteria) this;
        }

        public Criteria andQrcodeNameLikeInsensitive(String value) {
            addCriterion("upper(QRcode_name) like", value.toUpperCase(), "qrcodeName");
            return (Criteria) this;
        }

        public Criteria andMacAddLikeInsensitive(String value) {
            addCriterion("upper(mac_add) like", value.toUpperCase(), "macAdd");
            return (Criteria) this;
        }

        public Criteria andVersionLikeInsensitive(String value) {
            addCriterion("upper(version) like", value.toUpperCase(), "version");
            return (Criteria) this;
        }

        public Criteria andRemarkLikeInsensitive(String value) {
            addCriterion("upper(remark) like", value.toUpperCase(), "remark");
            return (Criteria) this;
        }

        public Criteria andWifiNameUseLikeInsensitive(String value) {
            addCriterion("upper(wifi_name_use) like", value.toUpperCase(), "wifiNameUse");
            return (Criteria) this;
        }

        public Criteria andWifiNameUsePasswordLikeInsensitive(String value) {
            addCriterion("upper(wifi_name_use_password) like", value.toUpperCase(), "wifiNameUsePassword");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeOneLikeInsensitive(String value) {
            addCriterion("upper(wifi_name_canusee_one) like", value.toUpperCase(), "wifiNameCanuseeOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordOneLikeInsensitive(String value) {
            addCriterion("upper(wifi_name_canusee_password_one) like", value.toUpperCase(), "wifiNameCanuseePasswordOne");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseeTwoLikeInsensitive(String value) {
            addCriterion("upper(wifi_name_canusee_two) like", value.toUpperCase(), "wifiNameCanuseeTwo");
            return (Criteria) this;
        }

        public Criteria andWifiNameCanuseePasswordTwoLikeInsensitive(String value) {
            addCriterion("upper(wifi_name_canusee_password_two) like", value.toUpperCase(), "wifiNameCanuseePasswordTwo");
            return (Criteria) this;
        }

        public Criteria andShopCodeLikeInsensitive(String value) {
            addCriterion("upper(shop_code) like", value.toUpperCase(), "shopCode");
            return (Criteria) this;
        }

        public Criteria andTipLikeInsensitive(String value) {
            addCriterion("upper(tip) like", value.toUpperCase(), "tip");
            return (Criteria) this;
        }

        public Criteria andAppVersionLikeInsensitive(String value) {
            addCriterion("upper(app_version) like", value.toUpperCase(), "appVersion");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}