package com.yr.net;

import com.yr.net.ad.service.impl.AdCodeDictionaryServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/1/13 5:48 下午
 */
@Component
public class InitRunner implements CommandLineRunner {

    @Override
    public void run(String... args) throws Exception {
        AdCodeDictionaryServiceImpl.initDictionary();
    }
}
