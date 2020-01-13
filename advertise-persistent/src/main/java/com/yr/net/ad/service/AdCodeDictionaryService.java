package com.yr.net.ad.service;

import com.yr.net.ad.model.AdCodeDictionary;

import java.util.List;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/1/13 6:35 下午
 */
public interface AdCodeDictionaryService {

    /**
     * 查询所有字典表信息
     * @return 字典表信息
     */
    List<AdCodeDictionary> selectAllDictionary();
}
