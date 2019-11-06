package com.yr.net.filter;

import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.session.IoSession;
import lombok.extern.slf4j.Slf4j;

/**
 * @author dengbp
 * @ClassName CheckMessgeFilter
 * @Description 校验报问过滤器
 * @date 2019/2/20 2:29 PM
 */
@Slf4j
public class CheckMessageFilter  extends IoFilterAdapter {

    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method...");
        nextFilter.sessionClosed(session);
    }


    @Override
    public void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception {
        log.info("call exceptionCaught method...");
        nextFilter.exceptionCaught(session,cause);
    }

    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket message) throws Exception {
        log.info("object id[{}],call messageReceived[{}] method...",this.hashCode(),message);
        nextFilter.messageReceived(session,message);
    }

    @Override
    public void messageSent(NextFilter nextFilter, IoSession session, AbstractPacket message) throws Exception {
        log.info("call messageSent[{}] method ...",message.getBody().getPayload());
        nextFilter.messageSent(session,message);
    }

    @Override
    public void filterClose(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call filterClose method...");
        nextFilter.filterClose(session);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
