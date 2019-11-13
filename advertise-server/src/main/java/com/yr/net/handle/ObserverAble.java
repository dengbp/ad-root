package com.yr.net.handle;

import com.yr.net.monitor.HttpHandleListener;
import com.yr.net.packet.AbstractPacket;

/**
 * @author dengbp
 * @ClassName ObServerable
 * @Description 被观察者
 * @date 2019/3/21 7:28 PM
 */
public interface ObserverAble {

    /**
     * Description todo
     * @Author dengbp
     * @Date 7:34 PM 2019/3/21
     * @param listener listener
     * @return void
     **/
    ObserverAble register(HttpHandleListener listener);

    /**
     * Description todo
     * @Author dengbp
     * @Date 7:35 PM 2019/3/21
     * @param listener listener
     * @return void
     **/
    void unRegister(HttpHandleListener listener);

    /**
     * Description todo
     * @param packet	packet
     * @return void void
     * @Author dengbp
     * @Date 16:57 2019-11-13
     **/
    void notifyObserver(AbstractPacket packet);

}
