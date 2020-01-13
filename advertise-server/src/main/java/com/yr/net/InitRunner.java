package com.yr.net;

import com.yr.net.ad.dao.AdCodeDictionaryMapper;
import com.yr.net.ad.model.AdCodeDictionary;
import com.yr.net.model.FinalModel;
import com.yr.net.util.SpringUtil;
import com.yr.net.utils.DictionaryUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/1/13 5:48 下午
 */
@Component
public class InitRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        DictionaryUtil.initDictionary();
    }
}
