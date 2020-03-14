package com.yr.net.ad.dao;

import com.yr.net.ad.model.ClickStatistics;
import com.yr.net.ad.model.ClickStatisticsCriteria;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.RowBounds;

public interface ClickStatisticsMapper {
    int countByExample(ClickStatisticsCriteria example);

    int deleteByExample(ClickStatisticsCriteria example);

    int deleteByPrimaryKey(Integer clickId);

    int insert(ClickStatistics record);

    int insertSelective(ClickStatistics record);

    List<ClickStatistics> selectByExampleWithRowbounds(ClickStatisticsCriteria example, RowBounds rowBounds);

    List<ClickStatistics> selectByExample(ClickStatisticsCriteria example);

    ClickStatistics selectByPrimaryKey(Integer clickId);

    int updateByExampleSelective(@Param("record") ClickStatistics record, @Param("example") ClickStatisticsCriteria example);

    int updateByExample(@Param("record") ClickStatistics record, @Param("example") ClickStatisticsCriteria example);

    int updateByPrimaryKeySelective(ClickStatistics record);

    int updateByPrimaryKey(ClickStatistics record);
}