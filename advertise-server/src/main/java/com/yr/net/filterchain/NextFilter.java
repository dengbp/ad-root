package com.yr.net.filterchain;

import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Packet;
import com.yr.net.session.IdleStatus;
import com.yr.net.session.IoSession;

/**
 * @author dengbp
 * @ClassName NextFilter
 * @Description TODO
 * @date 2019/1/12 11:06 AM
 */
public interface NextFilter {
        /**
         * Forwards <tt>sessionCreated</tt> event to next filter.
         *
         * @param session the session
         */
        void sessionCreated(IoSession session);

        /**
         * Forwards <tt>sessionOpened</tt> event to next filter.
         *
         * @param session the session
         */
        void sessionOpened(IoSession session);

        /**
         * Forwards <tt>sessionClosed</tt> event to next filter.
         *
         * @param session the session
         */
        void sessionClosed(IoSession session);


        /**
         * Forwards <tt>exceptionCaught</tt> event to next filter.
         *
         * @param session the session
         * @param cause   the cause
         */
        void exceptionCaught(IoSession session, Throwable cause);

        /**
         * Forwards <tt>messageReceived</tt> event to next filter.
         *
         * @param session the session
         * @param message the message
         */
        void messageReceived(IoSession session, AbstractPacket message);

        /**
         * Forwards <tt>messageSent</tt> event to next filter.
         *
         * @param session      the session
         * @param packet the write packet
         */
        void messageSent(IoSession session, AbstractPacket packet);

        /**
         * Forwards <tt>filterClose</tt> event to next filter.
         *
         * @param session the session
         */
        void filterClose(IoSession session);

        void sessionIdle(IoSession session, IdleStatus status);

        /**
         * Description 消息传输交换
         * @Author dengbp
         * @Date 12:51 AM 2019/2/25
         * @param session session
         * @param packet packet
         * @return void
         **/
        void exchange(IoSession session, AbstractPacket packet);

        /**
         * Description 安全认证
         * @Author dengbp
         * @Date 2:02 PM 2019/3/5
         * @param session session
         * @param packet packet
         * @return boolean
         **/
        boolean auth(IoSession session, AbstractPacket packet);


}
