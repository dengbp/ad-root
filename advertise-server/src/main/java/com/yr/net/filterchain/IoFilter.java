package com.yr.net.filterchain;

import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Packet;
import com.yr.net.session.IdleStatus;
import com.yr.net.session.IoSession;

/**
 * The interface Io filter.
 */
public interface IoFilter {
    void init() throws Exception;

    void destroy() throws Exception;

    /**
     * Invoked before this filter is added to the specified <tt>parent</tt>.
     * Please note that this method can be invoked more than once if
     * this filter is added to more than one parents.  This method is not
     * invoked before {@link #init()} is invoked.
     *
     * @param parent     the parent who called this method
     * @param name       the name assigned to this filter
     * @param nextFilter the {@link NextFilter} for this filter.  You can reuse                   this object until this filter is removed from the chain.
     * @throws Exception the exception
     */
    void onPreAdd(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception;

    /**
     * Forwards <tt>sessionIdle</tt> event to next filter.
     */
    void sessionIdle(NextFilter nextFilter, IoSession session, IdleStatus status) throws Exception;


    /**
     * Invoked after this filter is added to the specified <tt>parent</tt>.
     * Please note that this method can be invoked more than once if
     * this filter is added to more than one parents.  This method is not
     * invoked before {@link #init()} is invoked.
     *
     * @param parent     the parent who called this method
     * @param name       the name assigned to this filter
     * @param nextFilter the {@link NextFilter} for this filter.  You can reuse                   this object until this filter is removed from the chain.
     * @throws Exception the exception
     */
    void onPostAdd(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception;

    /**
     * Invoked before this filter is removed from the specified <tt>parent</tt>.
     * Please note that this method can be invoked more than once if
     * this filter is removed from more than one parents.
     * This method is always invoked before {@link #destroy()} is invoked.
     *
     * @param parent     the parent who called this method
     * @param name       the name assigned to this filter
     * @param nextFilter the {@link NextFilter} for this filter.  You can reuse                   this object until this filter is removed from the chain.
     * @throws Exception the exception
     */
    void onPreRemove(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception;

    /**
     * Invoked after this filter is removed from the specified <tt>parent</tt>.
     * Please note that this method can be invoked more than once if
     * this filter is removed from more than one parents.
     * This method is always invoked before {@link #destroy()} is invoked.
     *
     * @param parent     the parent who called this method
     * @param name       the name assigned to this filter
     * @param nextFilter the {@link NextFilter} for this filter.  You can reuse                   this object until this filter is removed from the chain.
     * @throws Exception the exception
     */
    void onPostRemove(IoFilterChain parent, String name, NextFilter nextFilter) throws Exception;

    void sessionCreated(NextFilter nextFilter, IoSession session) throws Exception;

    void sessionOpened(NextFilter nextFilter, IoSession session) throws Exception;

    void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception;


    void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception;
    void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket message) throws Exception;

    void messageSent(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception;

    void filterClose(NextFilter nextFilter, IoSession session) throws Exception;

    /**
     * Description 消息传输交换
     * @Author dengbp
     * @Date 12:51 AM 2019/2/25
     * @param session session
     * @param packet packet
     * @return void
     **/
    void exchange(NextFilter nextFilter, IoSession session, AbstractPacket packet);

    /**
     * Description doto
     * @Author dengbp
     * @Date 2:02 PM 2019/3/5
     * @param nextFilter nextFilter
     * @param session session
     * @param packet packet
     * @return boolean
     **/
    boolean auth(NextFilter nextFilter, IoSession session, AbstractPacket packet);
}
