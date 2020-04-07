package com.yr.net.ad.service;

import com.yr.net.ad.model.MessageInfoLog;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/4/7 4:14 下午
 */
public interface MessageInfoLogService {

    MessageInfoLog selectBySeq(String seq);

    void updateMessageInfoLog(MessageInfoLog messageInfoLog);

}
