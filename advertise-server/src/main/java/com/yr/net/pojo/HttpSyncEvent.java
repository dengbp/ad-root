package com.yr.net.pojo;

import com.yr.net.bean.Event;
import lombok.Data;

/**
 * @author dengbp
 * @ClassName HttpSyncEvent
 * @Description TODO
 * @date 2020-04-07 11:06
 */
@Data
public class HttpSyncEvent implements Event {

    private Object operate;

    private Thread thread;

    ThreadLocal<com.yr.net.http.HttpResponse> responseThreadLocal;

    public HttpSyncEvent(Object operate, Thread thread) {
        this.operate = operate;
        this.thread = thread;
    }
    public HttpSyncEvent() {
    }
}
