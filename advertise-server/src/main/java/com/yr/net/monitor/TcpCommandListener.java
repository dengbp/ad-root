package com.yr.net.monitor;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.ApplicationContextProvider;
import com.yr.net.ad.dao.MessageInfoLogMapper;
import com.yr.net.ad.model.MessageInfoLog;
import com.yr.net.ad.service.MessageInfoLogService;
import com.yr.net.ad.service.serviceimpl.MessageInfoLogServiceImpl;
import com.yr.net.config.PropertiesConfig;
import com.yr.net.handle.HttpServerInitializer;
import com.yr.net.http.HttpResponse;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Body;
import com.yr.net.packet.Head;
import com.yr.net.packet.PacketType;
import com.yr.net.pojo.HttpSyncEvent;
import com.yr.net.util.DateUtil;
import com.yr.net.util.IPUtil;
import com.yr.net.util.SpringUtil;
import lombok.extern.slf4j.Slf4j;

import java.net.SocketException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.locks.LockSupport;

/**
 * @author dengbp
 * @ClassName TcpCommandListener
 * @Description tcp 指令持久化
 * @date 2019-11-18 15:25
 */
@Slf4j
public class TcpCommandListener  implements HandleListener<AbstractPacket> {

    @Override
    public void listen(AbstractPacket packet) {
        if(PacketType.download == PacketType.getTypeByCode(packet.getHead().getType())){
            MessageInfoLogService bean = SpringUtil.getBean(MessageInfoLogServiceImpl.class);
            MessageInfoLog messageInfoLog = bean.selectBySeq(packet.getHead().getSeq().toString());
            if(messageInfoLog != null) {
                Body body = packet.getBody();
                if (body == null) {
                    messageInfoLog.setPayload("");
                } else {
                    messageInfoLog.setPayload(body.getPayload() == null ? "" : body.getPayload().toString());
                }
                bean.updateMessageInfoLog(messageInfoLog);
                return;
            }
        }
        Date date = new Date();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
        MessageInfoLogMapper messageInfoLogMapper = SpringUtil.getBean(MessageInfoLogMapper.class);
        Head head = packet.getHead();
        MessageInfoLog messageInfoLog = new MessageInfoLog();
        Body body = packet.getBody();
        if (body == null) {
            messageInfoLog.setPayload("");
        } else {
            messageInfoLog.setPayload(body.getPayload() == null ? "" : body.getPayload().toString());
        }
        messageInfoLog.setType(head.getType());
        messageInfoLog.setStatusCode(head.getStatusCode());
        messageInfoLog.setSessionId(head.getSessionID() + "");
        messageInfoLog.setPacketId(head.getPacketId() + "");
        messageInfoLog.setSeq(head.getSeq().toString());
        messageInfoLog.setContentCode(head.getContentCode());
        messageInfoLog.setVersion(head.getVersion());
        messageInfoLog.setPackSize(head.getPacketSize());
        messageInfoLog.setCreateTime(dateFormat.format(date));
        messageInfoLog.setSendTime(head.getTime() + "");
        try {
            messageInfoLog.setServerIp(IPUtil.getRealIp());
        } catch (SocketException e) {
            e.printStackTrace();
        }
        if (PacketType.obtainCaptureScreen == PacketType.getTypeByCode(packet.getHead().getType())) {
            PropertiesConfig propertiesConfig = (PropertiesConfig) ApplicationContextProvider.getBean("propertiesConfig");
            String path = propertiesConfig.getScreen_shot_url().concat("/").concat(DateUtil.format3(new Date()));
            JSONObject payload = (JSONObject)packet.getBody().getPayload();
            String filename = (String) payload.get("filename");
            messageInfoLog.setPayload(path.concat("/").concat(filename));
        }
        this.sinkToHttp(head.getSessionID(),head.getType(),head.getStatusCode());
        messageInfoLogMapper.insertSelective(messageInfoLog);
    }

    /**
     * Description 可以放到转换器里去做
     * @param sessionID
 * @param type
 * @param status
     * @return void
     * @Author dengbp
     * @Date 16:07 2020-04-07
     **/
    private void sinkToHttp(Long sessionID,String type,String status){
        String key = sessionID.toString().concat("-").concat(type);
        log.info("查找http指令下发key={}",key);
        HttpSyncEvent event = HttpServerInitializer.cache().getIfPresent(key);
        if (event != null){
            HttpResponse response = HttpServerInitializer.threadLocal().get(event.getThread());
            response.setCode(status);
            response.setFlag(true);
            LockSupport.unpark(event.getThread());

        }
    }

}
