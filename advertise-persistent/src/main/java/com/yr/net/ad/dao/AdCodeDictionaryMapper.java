package com.yr.net.ad.dao;

import com.yr.net.ad.model.AdCodeDictionary;
import com.yr.net.ad.model.AdCodeDictionaryCriteria;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.session.RowBounds;

public interface AdCodeDictionaryMapper {
    int countByExample(AdCodeDictionaryCriteria example);

    int deleteByExample(AdCodeDictionaryCriteria example);

    int deleteByPrimaryKey(Long id);

    int insert(AdCodeDictionary record);

    int insertSelective(AdCodeDictionary record);

    List<AdCodeDictionary> selectByExampleWithRowbounds(AdCodeDictionaryCriteria example, RowBounds rowBounds);

    List<AdCodeDictionary> selectByExample(AdCodeDictionaryCriteria example);

    AdCodeDictionary selectByPrimaryKey(Long id);

    int updateByExampleSelective(@Param("record") AdCodeDictionary record, @Param("example") AdCodeDictionaryCriteria example);

    int updateByExample(@Param("record") AdCodeDictionary record, @Param("example") AdCodeDictionaryCriteria example);

    int updateByPrimaryKeySelective(AdCodeDictionary record);

    int updateByPrimaryKey(AdCodeDictionary record);

    List<AdCodeDictionary> selectAllDictionary();
}