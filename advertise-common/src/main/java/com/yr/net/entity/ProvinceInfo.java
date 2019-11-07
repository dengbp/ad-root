package com.yr.net.entity;

import java.io.Serializable;

public class ProvinceInfo implements Serializable {
    private String provincecode;

    private String namecn;

    private String countrycode;

    private Integer sort;

    private static final long serialVersionUID = 1L;

    public String getProvincecode() {
        return provincecode;
    }

    public void setProvincecode(String provincecode) {
        this.provincecode = provincecode == null ? null : provincecode.trim();
    }

    public String getNamecn() {
        return namecn;
    }

    public void setNamecn(String namecn) {
        this.namecn = namecn == null ? null : namecn.trim();
    }

    public String getCountrycode() {
        return countrycode;
    }

    public void setCountrycode(String countrycode) {
        this.countrycode = countrycode == null ? null : countrycode.trim();
    }

    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", provincecode=").append(provincecode);
        sb.append(", namecn=").append(namecn);
        sb.append(", countrycode=").append(countrycode);
        sb.append(", sort=").append(sort);
        sb.append("]");
        return sb.toString();
    }
}