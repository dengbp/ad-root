package com.yr.net.ad.service.serviceimpl;

import com.yr.net.ad.dao.MessageInfoLogMapper;
import com.yr.net.ad.model.MessageInfoLog;
import com.yr.net.ad.model.MessageInfoLogCriteria;
import com.yr.net.ad.service.MessageInfoLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/4/7 4:15 下午
 */
@Service
public class MessageInfoLogServiceImpl implements MessageInfoLogService {

    @Autowired
    private MessageInfoLogMapper messageInfoLogMapper;

    @Override
    public MessageInfoLog selectBySeq(String seq) {
        MessageInfoLogCriteria messageInfoLogCriteria = new MessageInfoLogCriteria();
        MessageInfoLogCriteria.Criteria criteria = messageInfoLogCriteria.createCriteria();
        criteria.andSeqEqualTo(seq);
        List<MessageInfoLog> messageInfoLogs = messageInfoLogMapper.selectByExample(messageInfoLogCriteria);
        if(!messageInfoLogs.isEmpty()){
            return messageInfoLogs.get(0);
        }
        return null;
    }

    @Override
    public void updateMessageInfoLog(MessageInfoLog messageInfoLog) {
        messageInfoLogMapper.updateByPrimaryKeySelective(messageInfoLog);
    }
}
