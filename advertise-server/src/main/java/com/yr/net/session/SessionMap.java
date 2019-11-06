package com.yr.net.session;

import org.apache.commons.lang3.StringUtils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author dengbp
 * @ClassName SessionMap
 * @Description TODO
 * @date 2019/2/25 1:47 AM
 */
@Deprecated
public class SessionMap{
    /** 终端session*/
    private static Map<String, AbstractIoSession> map0 = new ConcurrentHashMap<>();
    private static Map<Long, AbstractIoSession> map1 = new ConcurrentHashMap<>();

    public int size() {
        return map0.size();
    }

    public boolean isEmpty() {
        return map0.isEmpty();
    }


    public AbstractIoSession get(SessionKey key) {
        if (StringUtils.isNotBlank(key.channelId)){
            return map0.get(key.channelId);
        }
        if(key.sessionId != null){
            return map1.get(key.sessionId);
        }
        return null;
    }

    public void put(SessionKey key, AbstractIoSession value) {
        if (StringUtils.isNotBlank(key.channelId)){
            map0.put(key.channelId,value);
        }
        if(key.sessionId != null){
            map1.put(key.sessionId,value);
        }
    }

    public boolean containsKey(SessionKey key){
        if (StringUtils.isNotBlank(key.channelId)){
            return map0.containsKey(key.channelId);
        }
        if(key.sessionId != null){
            return map1.containsKey(key.sessionId);
        }
        return false;
    }

    public AbstractIoSession remove(SessionKey key) {
        if (StringUtils.isNotBlank(key.channelId)){
            return map0.remove(key.channelId);
        }
        if(key.sessionId != null){
            return map1.remove(key.sessionId);
        }
        return null;
    }

    public void clear() {
        map0.clear();
        map1.clear();
    }

    public static class SessionKey{
        private final String channelId;
        private final Long sessionId;

        /**
         * Description doto
         * @Author dengbp
         * @Date 4:38 PM 2019/2/25
         * @param channelId channelId
         * @param sessionId sessionId
         * @return
         **/
        public SessionKey(String channelId, Long sessionId) {
            this.channelId = channelId;
            this.sessionId = sessionId;
        }
    }

}
