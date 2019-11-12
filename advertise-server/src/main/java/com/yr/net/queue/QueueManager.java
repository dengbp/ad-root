package com.yr.net.queue;

import java.util.concurrent.atomic.AtomicReference;

/**
 * @author dengbp
 * @ClassName QueueManager
 * @Description TODO
 * @date 2019-11-12 18:24
 */
public final class QueueManager {

    private static volatile AtomicReference<HttpReqQueue> httpReqQueueAtomicReference = new AtomicReference<>();


    public static Queue getQueue(QueueType type){
        if(QueueType.HTTP_QUEUE==type){
            httpReqQueueAtomicReference.compareAndSet(null,new HttpReqQueue());
            return httpReqQueueAtomicReference.get();
        }
        return null;
    }

    public enum QueueType{
        HTTP_QUEUE;

    }
}
