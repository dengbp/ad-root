package com.yr.net.ad.dao;

import com.yr.net.ad.model.MessageInfoLog;
import com.yr.net.ad.model.MessageInfoLogCriteria;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.RowBounds;

public interface MessageInfoLogMapper {
    int countByExample(MessageInfoLogCriteria example);

    int deleteByExample(MessageInfoLogCriteria example);

    int deleteByPrimaryKey(Long messageId);

    int insert(MessageInfoLog record);

    int insertSelective(MessageInfoLog record);

    List<MessageInfoLog> selectByExampleWithRowbounds(MessageInfoLogCriteria example, RowBounds rowBounds);

    List<MessageInfoLog> selectByExample(MessageInfoLogCriteria example);

    MessageInfoLog selectByPrimaryKey(Long messageId);

    int updateByExampleSelective(@Param("record") MessageInfoLog record, @Param("example") MessageInfoLogCriteria example);

    int updateByExample(@Param("record") MessageInfoLog record, @Param("example") MessageInfoLogCriteria example);

    int updateByPrimaryKeySelective(MessageInfoLog record);

    int updateByPrimaryKey(MessageInfoLog record);
}