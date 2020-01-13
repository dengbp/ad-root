package com.yr.net.ad.service.impl;

import com.yr.net.ad.dao.AdCodeDictionaryMapper;
import com.yr.net.ad.finalModel.FinalModel;
import com.yr.net.ad.model.AdCodeDictionary;
import com.yr.net.ad.service.AdCodeDictionaryService;
import com.yr.net.util.SpringUtil;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/1/13 6:36 下午
 */
public class AdCodeDictionaryServiceImpl implements AdCodeDictionaryService {

   @Autowired
   private AdCodeDictionaryMapper adCodeDictionaryMapper;

    @Override
    public List<AdCodeDictionary> selectAllDictionary() {
        return adCodeDictionaryMapper.selectAllDictionary();
    }

    public static void initDictionary(){
        AdCodeDictionaryServiceImpl bean = SpringUtil.getBean(AdCodeDictionaryServiceImpl.class);
        List<AdCodeDictionary> dictionaryList = bean.selectAllDictionary();
        for(AdCodeDictionary ad : dictionaryList){
            FinalModel.dictionaryMap.put(ad.getFunCode(),ad.getDescription());
        }
    }
}
