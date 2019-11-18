package com.yr.net.handle;

import com.yr.net.monitor.HandleListener;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.queue.Queue;
import com.yr.net.queue.QueueManager;

import java.util.concurrent.ExecutorService;

/**
 * @author dengbp
 * @ClassName ObServerable
 * @Description 被观察者
 * @date 2019/3/21 7:28 PM
 */
public interface ObserverAble {



    /**
     * Description register
     * @param listener	 listener
     * @return com.yr.net.handle.ObserverAble
     * @Author dengbp
     * @Date 15:37 2019-11-18
     **/
    ObserverAble register(HandleListener listener);

    /**
     * Description unRegister
     * @param listener	 listener
     * @Author dengbp
     * @Date 15:37 2019-11-18
     **/
    void unRegister(HandleListener listener);

    /**
     * Description notifyObserver
     * @param packet	packet
     * @Author dengbp
     * @Date 15:38 2019-11-18
     **/
    void notifyObserver(AbstractPacket packet);

    /**
     * Description consumer
     * @param executor	 executor
     * @param type	 type
     * @Author dengbp
     * @Date 15:38 2019-11-18
     **/
    default void consumer(ExecutorService executor,QueueManager.QueueType type){
        if (executor==null){
            throw new NullPointerException("parameter executor is null...");
        }
        Queue queue = QueueManager.getQueue(type);
        AbstractPacket packet = null;
        for ( ;; ){
            try {
                packet = (AbstractPacket) queue.take();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            AbstractPacket finalPacket = packet;
            executor.execute(()->notifyObserver(finalPacket));
        }
    }
}
