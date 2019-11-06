package com.yr.net.session;

import com.yr.net.filterchain.IoFilterChain;
import com.yr.net.handle.IoHandler;
import com.yr.net.handle.SessionHandler;
import io.netty.channel.Channel;

import java.net.SocketAddress;
import java.util.Set;


/**
 * @author dengbp
 */
public interface IoSession {

    public static final String REQ_TYPE = "reqType";
    /**
     * Description doto
     * @Author dengbp
     * @Date 9:02 PM 2019/3/8
     * @return long
     **/
    long getId();

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:12 PM 2019/3/8
     * @param  id id
     * @return void
     **/
    void setId(long id);

    /**
     * Description doto
     * @Author dengbp
     * @Date 8:16 PM 2019/2/21
     * @return io.netty.channel.Channel
     **/
    Channel getChannel();


    /**
     * @return the {@link IoHandler} which handles this session.
     */
    SessionHandler getHandler();

    /**
     * @return the configuration of this session.
     */
    IoSessionConfig getConfig();

    /**
     * @return the filter chain that only affects this session.
     */
    IoFilterChain getFilterChain();


    void read();


    void write(Object message);




    void close(boolean immediately);


    /**
     * Returns the value of the user-defined attribute of this session.
     *
     * @param key the key of the attribute
     * @return <tt>null</tt> if there is no attribute with the specified key
     */
    Object getAttribute(Object key);

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:27 PM 2019/3/8
     * @param key, defaultValue]
     * @return java.lang.Object
     **/
    Object getAttribute(Object key, Object defaultValue);

    /**
     * Sets a user-defined attribute.
     *
     * @param key   the key of the attribute
     * @param value the value of the attribute
     * @return The old value of the attribute.  <tt>null</tt> if it is new.
     */
    Object setAttribute(Object key, Object value);

    /**
     * Sets a user defined attribute without a value.  This is useful when
     * you just want to put a 'mark' attribute.  Its value is set to
     * {@link Boolean#TRUE}.
     *
     * @param key the key of the attribute
     * @return The old value of the attribute.  <tt>null</tt> if it is new.
     */
    Object setAttribute(Object key);


    /**
     * Removes a user-defined attribute with the specified key.
     *
     * @return The old value of the attribute.  <tt>null</tt> if not found.
     */
    Object removeAttribute(Object key);

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:27 PM 2019/3/8
     * @param key, value
     * @return boolean
     **/
    boolean removeAttribute(Object key, Object value);

   /**
    * Description doto
    * @Author dengbp
    * @Date 9:26 PM 2019/3/8
    * @param key, oldValue, newValue
    * @return boolean
    **/
    boolean replaceAttribute(Object key, Object oldValue, Object newValue);

    /**
     * Returns <tt>true</tt> if this session contains the attribute with
     * the specified <tt>key</tt>.
     */
    boolean containsAttribute(Object key);

    /**
     * Returns the set of keys of all user-defined attributes.
     */
    Set<Object> getAttributeKeys();

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:23 PM 2019/3/8
     * @return boolean
     **/
    boolean isConnected();

   /**
    * Description doto
    * @Author dengbp
    * @Date 9:23 PM 2019/3/8
    * @return boolean
    **/
    boolean isClosing();

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:28 PM 2019/3/8
     * @param connected connected
     * @return void
     **/
    void setConnected(boolean connected);

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:28 PM 2019/3/8
     * @param closing closing
     * @return void
     **/
    void setClosing(boolean closing);

    /**
     * @return the session's creation time in milliseconds
     */
    long getCreationTime();
    /**
     * Returns <code>true</code> if this session is idle for the specified
     * {@link IdleStatus}.
     */
    boolean isIdle(IdleStatus status);

    /**
     * Returns <code>true</code> if this session is {@link IdleStatus#READER_IDLE}.
     * @see #isIdle(IdleStatus)
     */
    boolean isReaderIdle();

    /**
     * Returns <code>true</code> if this session is {@link IdleStatus#WRITER_IDLE}.
     * @see #isIdle(IdleStatus)
     */
    boolean isWriterIdle();

    /**
     * Returns <code>true</code> if this session is {@link IdleStatus#BOTH_IDLE}.
     * @see #isIdle(IdleStatus)
     */
    boolean isBothIdle();

    /**
     * Returns the number of the fired continuous <tt>sessionIdle</tt> events
     * for the specified {@link IdleStatus}.
     * <p/>
     * If <tt>sessionIdle</tt> event is fired first after some time after I/O,
     * <tt>idleCount</tt> becomes <tt>1</tt>.  <tt>idleCount</tt> resets to
     * <tt>0</tt> if any I/O occurs again, otherwise it increases to
     * <tt>2</tt> and so on if <tt>sessionIdle</tt> event is fired again without
     * any I/O between two (or more) <tt>sessionIdle</tt> events.
     */
    int getIdleCount(IdleStatus status);

    /**
     * Returns the number of the fired continuous <tt>sessionIdle</tt> events
     * for {@link IdleStatus#READER_IDLE}.
     * @see #getIdleCount(IdleStatus)
     */
    int getReaderIdleCount();

    /**
     * Returns the number of the fired continuous <tt>sessionIdle</tt> events
     * for {@link IdleStatus#WRITER_IDLE}.
     * @see #getIdleCount(IdleStatus)
     */
    int getWriterIdleCount();

    /**
     * Returns the number of the fired continuous <tt>sessionIdle</tt> events
     * for {@link IdleStatus#BOTH_IDLE}.
     * @see #getIdleCount(IdleStatus)
     */
    int getBothIdleCount();

    /**
     * Returns the time in milliseconds when the last <tt>sessionIdle</tt> event
     * is fired for the specified {@link IdleStatus}.
     */
    long getLastIdleTime(IdleStatus status);

    /**
     * Returns the time in milliseconds when the last <tt>sessionIdle</tt> event
     * is fired for {@link IdleStatus#READER_IDLE}.
     * @see #getLastIdleTime(IdleStatus)
     */
    long getLastReaderIdleTime();

    /**
     * Returns the time in milliseconds when the last <tt>sessionIdle</tt> event
     * is fired for {@link IdleStatus#WRITER_IDLE}.
     * @see #getLastIdleTime(IdleStatus)
     */
    long getLastWriterIdleTime();

    /**
     * Returns the time in milliseconds when the last <tt>sessionIdle</tt> event
     * is fired for {@link IdleStatus#BOTH_IDLE}.
     * @see #getLastIdleTime(IdleStatus)
     */
    long getLastBothIdleTime();

    /**
     * Description 获取订阅通道
     * @Author dengbp
     * @Date 10:27 AM 2019/3/18
     * @return java.util.Set<java.lang.String>
     **/
    Set<Long> getSubscribers();

    /**
     * Description 订阅
     * @Author dengbp
     * @Date 10:42 AM 2019/3/18
     * @param sessionId sessionId
     * @return void
     **/
    void subscribe(Long sessionId);

    /**
     * Description 取消订阅
     * @Author dengbp
     * @Date 10:47 AM 2019/3/18
     * @param sessionId sessionId
     * @return void
     **/
    void unSubscribe(Long sessionId);

    /**
     * Description 清除所有订阅者（当被订阅通道关闭时用）
     * @Author dengbp
     * @Date 10:24 AM 2019/4/22
     * @return void
     **/
    void cleanSubscribers();

}
