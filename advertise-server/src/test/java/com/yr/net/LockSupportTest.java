package com.yr.net;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.handle.HttpServerInitializer;
import com.yr.net.http.HttpResponse;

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
        HttpServerInitializer.threadLocal().put(new Long(22),HttpResponse.fail().setFlag(false));
        System.out.println(1111);
       new Thread(new Th(Thread.currentThread())).start();
        LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(60));
        HttpResponse response = HttpServerInitializer.threadLocal().remove(new Long(22));
        String result = JSONObject.toJSONString(response);
        System.out.println("http响应内容:"+result);
        System.out.println("end");
    }


}

class Th implements Runnable{
    private final Thread thread;

    Th(Thread thread) {
        this.thread = thread;
    }

    @Override
    public void run() {
        HttpResponse response = HttpServerInitializer.threadLocal().get(new Long(22));
        response.setCode("403");
        response.setFlag(true);
        System.out.println("解除");
        LockSupport.unpark(thread);
        System.out.println(HttpServerInitializer.threadLocal().get(12L));
    }
}
