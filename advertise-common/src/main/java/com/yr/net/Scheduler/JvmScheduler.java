package com.yr.net.Scheduler;

import com.yr.net.util.JvmInfoUtil;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * @author dengbp
 * @ClassName JvmScheduler
 * @Description TODO
 * @date 2019/2/21 6:01 PM
 */

@Component
public class JvmScheduler {

    @Scheduled(cron="0 0/3 * * * ? ")
    public void statusCheck() {
        JvmInfoUtil.print();
    }
}
