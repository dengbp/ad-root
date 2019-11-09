package com.yr.net;


import com.yr.net.config.PropertiesConfig;
import com.yr.net.monitor.BeanServer;
import com.yr.net.server.AbstractServer;
import com.yr.net.server.DeviceServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportResource;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Description 服务启动类
 *
 * @Author
 * @Date 下午12 :51 2018/12/14
 * @Param
 * @return
 */
@SpringBootApplication
@EnableScheduling
@ImportResource("classpath:application-db.xml")
public class BootApplication {
    /**
     * The Log.
     */
    static Logger log = LoggerFactory.getLogger(BootApplication.class);
    private static int DEVICE_PORT = 9001;
    private static int WS_PORT = 9002;

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     * @throws Exception the exception
     */
    public static void main(String[] args) throws Exception {
        SpringApplication.run(BootApplication.class, args);
        PropertiesConfig propertiesConfig = (PropertiesConfig)ApplicationContextProvider.getBean("propertiesConfig");
        if (propertiesConfig!=null){
            DEVICE_PORT = propertiesConfig.getPort().getDevice();
        }
        log.info("begin start server...");
        Thread deviceServerT = new Thread(() -> {
            AbstractServer deviceServer = new DeviceServer(DEVICE_PORT);
            deviceServer.start();
        }, "deviceServerT");
        deviceServerT.start();

        log.info("start server success...");
        new Thread(() -> print()).start();
    }

    private static void print(){
        for (;;){
            try {
                Thread.sleep(BeanServer.INTERVAL);
                log.info("======设备当前连接数={},小程序当前连接数={}", BeanServer.getDeviceConnectNum().get(),BeanServer.getAppConnectNum().get());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}