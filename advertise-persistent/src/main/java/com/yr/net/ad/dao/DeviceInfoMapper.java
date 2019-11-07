package com.yr.net.ad.dao;

import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.ad.model.DeviceInfoCriteria;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.RowBounds;

public interface DeviceInfoMapper {
    int countByExample(DeviceInfoCriteria example);

    int deleteByExample(DeviceInfoCriteria example);

    int deleteByPrimaryKey(Long id);

    int insert(DeviceInfo record);

    int insertSelective(DeviceInfo record);

    List<DeviceInfo> selectByExampleWithRowbounds(DeviceInfoCriteria example, RowBounds rowBounds);

    List<DeviceInfo> selectByExample(DeviceInfoCriteria example);

    DeviceInfo selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") DeviceInfo record, @Param("example") DeviceInfoCriteria example);

    int updateByExample(@Param("record") DeviceInfo record, @Param("example") DeviceInfoCriteria example);

    int updateByPrimaryKeySelective(DeviceInfo record);

    int updateByPrimaryKey(DeviceInfo record);
}