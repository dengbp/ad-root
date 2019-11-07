package com.yr.net.filter;

import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.session.IoSession;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author dengbp
 * @ClassName SessionAttributeInitializingFilter
 * @Description session 属性初始化
 * @date 2019/2/20 3:52 PM
 */
@Slf4j
public class SessionAttributeInitializingFilter  extends IoFilterAdapter {
    private final Map<String, Object> attributes = new ConcurrentHashMap<String, Object>();


    public Object getAttribute(String key) {
        return attributes.get(key);
    }

    public Object setAttribute(String key, Object value) {
        if (value == null) {
            return removeAttribute(key);
        }

        return attributes.put(key, value);
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 4:03 PM 2019/2/20
     * @param key key
     * @return java.lang.Object
     **/
    public Object setAttribute(String key) {
        return attributes.put(key, Boolean.TRUE);
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 4:03 PM 2019/2/20
     * @param key key
     * @return java.lang.Object
     **/
    public Object removeAttribute(String key) {
        return attributes.remove(key);
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 4:03 PM 2019/2/20
     * @param key key
     * @return boolean
     **/
    boolean containsAttribute(String key) {
        return attributes.containsKey(key);
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 4:03 PM 2019/2/20
     * @return java.util.Set<java.lang.String>
     **/
    public Set<String> getAttributeKeys() {
        return attributes.keySet();
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 4:02 PM 2019/2/20
     * @param attributes attributes
     * @return void
     **/
    private void setAttributes(Map<String, ? extends Object> attributes) {
        if (attributes == null) {
            attributes = new ConcurrentHashMap<String, Object>();
        }

        this.attributes.clear();
        this.attributes.putAll(attributes);
    }

    /**
     * Description doto
     * @Author dengbp
     * @Date 3:55 PM 2019/2/20
     * @param nextFilter nextFilter
     * @param session session
     * @return void
     **/
    @Override
    public void sessionCreated(NextFilter nextFilter, IoSession session) throws Exception {
        for (Map.Entry<String, Object> e : attributes.entrySet()) {
            session.setAttribute(e.getKey(), e.getValue());
        }
        nextFilter.sessionCreated(session);
    }

    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        nextFilter.sessionClosed(session);
    }


    @Override
    public void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception {
        nextFilter.exceptionCaught(session,cause);
    }

    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket message) throws Exception {

        nextFilter.messageReceived(session,message);
    }

    @Override
    public void filterClose(NextFilter nextFilter, IoSession session) throws Exception {
        nextFilter.filterClose(session);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
