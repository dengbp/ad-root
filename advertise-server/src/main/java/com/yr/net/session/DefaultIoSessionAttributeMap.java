package com.yr.net.session;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author dengbp
 * @ClassName DefaultIoSessionAttributeMap
 * @Description session属性设置
 * @date 2019/1/12 1:31 PM
 */
public class DefaultIoSessionAttributeMap implements IoSessionAttributeMap{

    private final ConcurrentHashMap<Object, Object> attributes = new ConcurrentHashMap<Object, Object>(4);

    /**
     * Default constructor
     */
    public DefaultIoSessionAttributeMap() {
        super();
    }

    /**
     * {@dengbp}
     */
    @Override
    public Object getAttribute(IoSession session, Object key, Object defaultValue) {
        if (key == null) {
            throw new IllegalArgumentException("key");
        }

        if (defaultValue == null) {
            return attributes.get(key);
        }

        Object object = attributes.putIfAbsent(key, defaultValue);

        if (object == null) {
            return defaultValue;
        } else {
            return object;
        }
    }

    /**
     * {@dengbp}
     */
    @Override
    public Object setAttribute(IoSession session, Object key, Object value) {
        if (key == null) {
            throw new IllegalArgumentException("key");
        }

        if (value == null) {
            return attributes.remove(key);
        }

        return attributes.put(key, value);
    }

    /**
     * {@dengbp}
     */
    @Override
    public Object setAttributeIfAbsent(IoSession session, Object key, Object value) {
        if (key == null) {
            throw new IllegalArgumentException("key");
        }

        if (value == null) {
            return null;
        }

        return attributes.putIfAbsent(key, value);
    }

    /**
     * {@dengbp}
     */
    @Override
    public Object removeAttribute(IoSession session, Object key) {
        if (key == null) {
            throw new IllegalArgumentException("key");
        }

        return attributes.remove(key);
    }

    /**
     * {@dengbp}
     */
    @Override
    public boolean removeAttribute(IoSession session, Object key, Object value) {
        if (key == null) {
            throw new IllegalArgumentException("key");
        }

        if (value == null) {
            return false;
        }

        try {
            return attributes.remove(key, value);
        } catch (NullPointerException e) {
            return false;
        }
    }

    /**
     * {@dengbp}
     */
    @Override
    public boolean replaceAttribute(IoSession session, Object key, Object oldValue, Object newValue) {
        try {
            return attributes.replace(key, oldValue, newValue);
        } catch (NullPointerException e) {
        }

        return false;
    }

    /**
     * {@dengbp}
     */
    @Override
    public boolean containsAttribute(IoSession session, Object key) {
        return attributes.containsKey(key);
    }

    /**
     * {@dengbp}
     */
    @Override
    public Set<Object> getAttributeKeys(IoSession session) {
        synchronized (attributes) {
            return new HashSet<Object>(attributes.keySet());
        }
    }

    /**
     * {@dengbp}
     */
    @Override
    public void dispose(IoSession session) throws Exception {
        // Do nothing
    }
}
