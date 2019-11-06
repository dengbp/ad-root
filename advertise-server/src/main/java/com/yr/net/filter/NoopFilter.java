package com.yr.net.filter;

import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.IoFilterChain;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.session.IdleStatus;
import com.yr.net.session.IoSession;
import lombok.extern.slf4j.Slf4j;

/**
 * @author dengbp
 */
@Slf4j
public class NoopFilter extends IoFilterAdapter {
    /**
     * Default Constructor.
     */
    public NoopFilter() {
        super();
    }

    @Override
    public void init() throws Exception {
        super.init();
        log.info("call init method...");
    }

    @Override
    public void destroy() throws Exception {
        super.destroy();
        log.info("call destroy method...");
    }

    @Override
    public void onPreAdd(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception {
        log.info("call onPreAdd method...");
    }

    @Override
    public void sessionIdle(NextFilter nextFilter, IoSession session, IdleStatus status) throws Exception {
        log.info("call sessionIdle method...");
        nextFilter.sessionIdle(session,status);
    }

    @Override
    public void onPostAdd(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception {
        log.info("call onPostAdd method...");
    }

    @Override
    public void onPreRemove(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception {
        log.info("call onPreRemove method...");
    }

    @Override
    public void onPostRemove(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception {
        log.info("call onPostRemove method...");
    }

    @Override
    public void sessionCreated(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionCreated method...");
        nextFilter.sessionCreated(session);
    }

    @Override
    public void sessionOpened(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionOpened method...");
        nextFilter.sessionOpened(session);
    }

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
