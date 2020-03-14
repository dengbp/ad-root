package com.yr.net.ad.model;

import java.util.ArrayList;
import java.util.List;

public class ClickStatisticsCriteria {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public ClickStatisticsCriteria() {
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

        public Criteria andClickIdIsNull() {
            addCriterion("click_id is null");
            return (Criteria) this;
        }

        public Criteria andClickIdIsNotNull() {
            addCriterion("click_id is not null");
            return (Criteria) this;
        }

        public Criteria andClickIdEqualTo(Integer value) {
            addCriterion("click_id =", value, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdNotEqualTo(Integer value) {
            addCriterion("click_id <>", value, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdGreaterThan(Integer value) {
            addCriterion("click_id >", value, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("click_id >=", value, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdLessThan(Integer value) {
            addCriterion("click_id <", value, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdLessThanOrEqualTo(Integer value) {
            addCriterion("click_id <=", value, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdIn(List<Integer> values) {
            addCriterion("click_id in", values, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdNotIn(List<Integer> values) {
            addCriterion("click_id not in", values, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdBetween(Integer value1, Integer value2) {
            addCriterion("click_id between", value1, value2, "clickId");
            return (Criteria) this;
        }

        public Criteria andClickIdNotBetween(Integer value1, Integer value2) {
            addCriterion("click_id not between", value1, value2, "clickId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdIsNull() {
            addCriterion("device_id is null");
            return (Criteria) this;
        }

        public Criteria andDeviceIdIsNotNull() {
            addCriterion("device_id is not null");
            return (Criteria) this;
        }

        public Criteria andDeviceIdEqualTo(Integer value) {
            addCriterion("device_id =", value, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdNotEqualTo(Integer value) {
            addCriterion("device_id <>", value, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdGreaterThan(Integer value) {
            addCriterion("device_id >", value, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdGreaterThanOrEqualTo(Integer value) {
            addCriterion("device_id >=", value, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdLessThan(Integer value) {
            addCriterion("device_id <", value, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdLessThanOrEqualTo(Integer value) {
            addCriterion("device_id <=", value, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdIn(List<Integer> values) {
            addCriterion("device_id in", values, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdNotIn(List<Integer> values) {
            addCriterion("device_id not in", values, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdBetween(Integer value1, Integer value2) {
            addCriterion("device_id between", value1, value2, "deviceId");
            return (Criteria) this;
        }

        public Criteria andDeviceIdNotBetween(Integer value1, Integer value2) {
            addCriterion("device_id not between", value1, value2, "deviceId");
            return (Criteria) this;
        }

        public Criteria andClickTotalIsNull() {
            addCriterion("click_total is null");
            return (Criteria) this;
        }

        public Criteria andClickTotalIsNotNull() {
            addCriterion("click_total is not null");
            return (Criteria) this;
        }

        public Criteria andClickTotalEqualTo(Integer value) {
            addCriterion("click_total =", value, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalNotEqualTo(Integer value) {
            addCriterion("click_total <>", value, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalGreaterThan(Integer value) {
            addCriterion("click_total >", value, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalGreaterThanOrEqualTo(Integer value) {
            addCriterion("click_total >=", value, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalLessThan(Integer value) {
            addCriterion("click_total <", value, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalLessThanOrEqualTo(Integer value) {
            addCriterion("click_total <=", value, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalIn(List<Integer> values) {
            addCriterion("click_total in", values, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalNotIn(List<Integer> values) {
            addCriterion("click_total not in", values, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalBetween(Integer value1, Integer value2) {
            addCriterion("click_total between", value1, value2, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andClickTotalNotBetween(Integer value1, Integer value2) {
            addCriterion("click_total not between", value1, value2, "clickTotal");
            return (Criteria) this;
        }

        public Criteria andRecordDateIsNull() {
            addCriterion("record_date is null");
            return (Criteria) this;
        }

        public Criteria andRecordDateIsNotNull() {
            addCriterion("record_date is not null");
            return (Criteria) this;
        }

        public Criteria andRecordDateEqualTo(Integer value) {
            addCriterion("record_date =", value, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateNotEqualTo(Integer value) {
            addCriterion("record_date <>", value, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateGreaterThan(Integer value) {
            addCriterion("record_date >", value, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateGreaterThanOrEqualTo(Integer value) {
            addCriterion("record_date >=", value, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateLessThan(Integer value) {
            addCriterion("record_date <", value, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateLessThanOrEqualTo(Integer value) {
            addCriterion("record_date <=", value, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateIn(List<Integer> values) {
            addCriterion("record_date in", values, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateNotIn(List<Integer> values) {
            addCriterion("record_date not in", values, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateBetween(Integer value1, Integer value2) {
            addCriterion("record_date between", value1, value2, "recordDate");
            return (Criteria) this;
        }

        public Criteria andRecordDateNotBetween(Integer value1, Integer value2) {
            addCriterion("record_date not between", value1, value2, "recordDate");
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