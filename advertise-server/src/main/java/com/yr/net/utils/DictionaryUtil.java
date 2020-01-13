package com.yr.net.utils;

import com.yr.net.ad.dao.AdCodeDictionaryMapper;
import com.yr.net.ad.model.AdCodeDictionary;
import com.yr.net.model.FinalModel;
import com.yr.net.util.SpringUtil;

import java.util.List;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/1/13 6:05 下午
 */
public class DictionaryUtil {
    public static void initDictionary(){
        AdCodeDictionaryMapper bean = SpringUtil.getBean(AdCodeDictionaryMapper.class);
        List<AdCodeDictionary> dictionaryList = bean.selectAllDictionary();
        for(AdCodeDictionary ad : dictionaryList){
            FinalModel.dictionaryMap.put(ad.getFunCode(),ad.getDescription());
        }
    }
}
