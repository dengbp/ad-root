package com.yr.net.transfer.producer;

import com.yr.net.transfer.broker.Message;

/**
 * @author dengbp
 * @ClassName Producer
 * @Description 生产者规范
 * @date 2019/7/1 4:57 PM
 */
public interface IProducer {

    void init();
    /**
     * Description todo
     * @Author dengbp
     * @Date 5:55 PM 2019/7/1
     * @param message message
     * @return void
     **/
    void produce(Message message);
    /**
     * Description todo
     * @Author dengbp
     * @Date 5:55 PM 2019/7/1
     * @return void
     **/
    void destroy();

}
