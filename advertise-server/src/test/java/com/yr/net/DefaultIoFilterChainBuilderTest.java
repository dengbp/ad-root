package com.yr.net;

import com.yr.net.filter.NoopFilter;
import com.yr.net.filterchain.*;
import com.yr.net.packet.SendPacket;
import com.yr.net.session.*;
import lombok.extern.slf4j.Slf4j;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.net.SocketAddress;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;


@Slf4j
public class DefaultIoFilterChainBuilderTest {
    private IoFilterChain chain = null;

    @Before
    public void setUp() throws Exception {
        AbstractIoSession session = SessionFactory.createSession(SessionType.WebChat,null);
        session.setConfig(new AbstractIoSessionConfig() {
            @Override
            protected void doSetAll(IoSessionConfig config) {
                // Do nothing
            }
        });

        chain = session.getFilterChain();
    }

    @After
    public void tearDown() throws Exception {
        // Do nothing
    }


    @Test
    public void testFilterChain() throws Exception {
        chain.addFirst("A", new NoopFilter());
        chain.addLast("B", new NoopFilter());
        chain.addFirst("C", new NoopFilter());
        chain.addLast("D", new NoopFilter());
//        chain.addBefore("B", "E", new NoopFilter());
//        chain.addBefore("C", "F", new NoopFilter());
//        chain.addAfter("B", "G", new NoopFilter());
//        chain.addAfter("D", "H", new NoopFilter());
        run1();

    }

    private void run1(){
        /*String sendMsg = "send msg";
        WriteRequest writeRequest = new DefaultWriteRequest(sendMsg);
        chain.fireMessageSent(writeRequest);
        String receiveMsg = "receive msg";
        chain.fireMessageReceived(receiveMsg);*/
    }


    private void run() {

        chain.fireSessionOpened();
        chain.fireMessageReceived(new SendPacket());
        chain.fireSessionIdle(IdleStatus.READER_IDLE);
        chain.fireSessionClosed();
//        chain.fireExceptionCaught(new Exception());

    }

}
