package com.yr.net;

import com.yr.net.queue.QueueManager;

/**
 * @author dengbp
 * @ClassName GetQueue
 * @Description TODO
 * @date 2019-11-12 19:34
 */
public class GetQueue {

    public static void main(String[] args) {
        QueueManager.getQueue(QueueManager.QueueType.HttpQueue);
    }
}
