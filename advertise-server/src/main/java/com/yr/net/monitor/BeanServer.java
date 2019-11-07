package com.yr.net.monitor;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author dengbp
 * @ClassName BeanServer
 * @Description TODO
 * @date 2019/3/17 1:00 AM
 */
public class BeanServer {

    public static final int INTERVAL = 15 * 1000;
    private static AtomicInteger deviceConnectNum = new AtomicInteger(0);
    private static AtomicInteger appConnectNum  = new AtomicInteger(0);

    public static AtomicInteger getDeviceConnectNum() {
        return deviceConnectNum;
    }

    public static AtomicInteger getAppConnectNum() {
        return appConnectNum;
    }
}
