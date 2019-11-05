package com.yr.net.ad.dao;

import com.yr.net.ad.model.deviceInfo;
import com.yr.net.ad.model.deviceInfoCriteria;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.RowBounds;

public interface deviceInfoMapper {
    int countByExample(deviceInfoCriteria example);

    int deleteByExample(deviceInfoCriteria example);

    int deleteByPrimaryKey(Long id);

    int insert(deviceInfo record);

    int insertSelective(deviceInfo record);

    List<deviceInfo> selectByExampleWithRowbounds(deviceInfoCriteria example, RowBounds rowBounds);

    List<deviceInfo> selectByExample(deviceInfoCriteria example);

    deviceInfo selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") deviceInfo record, @Param("example") deviceInfoCriteria example);

    int updateByExample(@Param("record") deviceInfo record, @Param("example") deviceInfoCriteria example);

    int updateByPrimaryKeySelective(deviceInfo record);

    int updateByPrimaryKey(deviceInfo record);
}