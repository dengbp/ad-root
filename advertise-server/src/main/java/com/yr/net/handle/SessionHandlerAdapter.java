package com.yr.net.handle;

import com.yr.net.session.IdleStatus;
import com.yr.net.session.IoSession;

/**
 * @author dengbp
 * @ClassName SessionHandlerAdapter
 * @Description TODO
 * @date 2019/1/16 2:24 PM
 */
public class SessionHandlerAdapter implements SessionHandler{
    @Override
    public void sessionCreated(IoSession session) throws Exception {

    }

    @Override
    public void sessionOpened(IoSession session) throws Exception {

    }

    @Override
    public void sessionClosed(IoSession session) throws Exception {

    }

    @Override
    public void sessionIdle(IoSession session, IdleStatus status) throws Exception {

    }

    @Override
    public void exceptionCaught(IoSession session, Throwable cause) throws Exception {

    }

    @Override
    public void messageReceived(IoSession session, Object message) throws Exception {

    }

    @Override
    public void messageSent(IoSession session, Object message) throws Exception {

    }
}
