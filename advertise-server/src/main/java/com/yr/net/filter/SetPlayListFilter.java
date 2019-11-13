package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.PacketType;
import com.yr.net.session.IoSession;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SetPlayListFilter extends IoFilterAdapter {
    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method... DownloadFilter");
        nextFilter.sessionClosed(session);
    }

    @Override
    public void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception {
        cause.printStackTrace();
        log.error(cause.getMessage());
        nextFilter.exceptionCaught(session,cause);
    }

    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        if(PacketType.playList == PacketType.getTypeByCode(packet.getHead().getType())){
            log.info("设置播放列表成功响应:{}", JSONObject.toJSONString(packet));
        }
        nextFilter.messageReceived(session, packet);
    }
}
