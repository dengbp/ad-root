package com.yr.net;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/**
 * @author dengbp
 * @ClassName LockSupportTest
 * @Description TODO
 * @date 2020-04-07 17:55
 */
public class LockSupportTest {

    public static void main(String[] args) {
        System.out.println(1111);
       new Thread(new Th(Thread.currentThread())).start();
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(60));
        System.out.println("22222");
    }


}

class Th implements Runnable{
    private final Thread thread;

    Th(Thread thread) {
        this.thread = thread;
    }

    @Override
    public void run() {
        System.out.println("解除");
        LockSupport.unpark(thread);
    }
}
