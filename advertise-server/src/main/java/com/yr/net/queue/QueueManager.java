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
    private static volatile AtomicReference<TcpCommandQueue> tcpCommandQueueAtomicReference = new AtomicReference<>();


    public static Queue getQueue(QueueType type){
        if(QueueType.HTTP_QUEUE==type){
            httpReqQueueAtomicReference.compareAndSet(null,new HttpReqQueue());
            return httpReqQueueAtomicReference.get();
        }
        if(QueueType.TCP_COMMAND_QUEUE==type){
            tcpCommandQueueAtomicReference.compareAndSet(null,new TcpCommandQueue());
            return tcpCommandQueueAtomicReference.get();
        }
        return null;
    }

    public enum QueueType{
        HTTP_QUEUE,
        TCP_COMMAND_QUEUE;

    }
}
