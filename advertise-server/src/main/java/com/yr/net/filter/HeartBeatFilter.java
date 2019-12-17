package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ErrorCode;
import com.yr.net.packet.PacketType;
import com.yr.net.session.IoSession;
import com.yr.net.session.SessionFactory;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;

/**
 * @author dengbp
 * @ClassName HeartBeatFilter
 * @Description TODO
 * @date 2019-11-12 19:38
 */
@Slf4j
public class HeartBeatFilter extends IoFilterAdapter {
    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket message) throws Exception {
        if (StringUtils.equals(PacketType.heartBeat.getCode(),message.getHead().getType())){
            Object heartBeat = JSONObject.toJSON(message);
            log.info("received heart-beat from client:{}", heartBeat);
            nextFilter.messageSent(session,message);
            log.info("response heart-beat to client:{}", heartBeat);
            return;
        }
        nextFilter.messageReceived(session, message);
    }
}
