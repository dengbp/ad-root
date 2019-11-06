package com.yr.net.entity;

import java.io.Serializable;

public class CityInfo implements Serializable {
    private Integer citycode;

    private Integer sort;

    private Integer provincecode;

    private String namecn;

    private static final long serialVersionUID = 1L;

    public Integer getCitycode() {
        return citycode;
    }

    public void setCitycode(Integer citycode) {
        this.citycode = citycode;
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    public Integer getProvincecode() {
        return provincecode;
    }

    public void setProvincecode(Integer provincecode) {
        this.provincecode = provincecode;
    }

    public String getNamecn() {
        return namecn;
    }

    public void setNamecn(String namecn) {
        this.namecn = namecn == null ? null : namecn.trim();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", citycode=").append(citycode);
        sb.append(", sort=").append(sort);
        sb.append(", provincecode=").append(provincecode);
        sb.append(", namecn=").append(namecn);
        sb.append("]");
        return sb.toString();
    }
}