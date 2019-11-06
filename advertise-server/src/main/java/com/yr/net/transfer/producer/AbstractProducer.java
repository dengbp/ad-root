package com.yr.net.transfer.producer;

import com.yr.net.transfer.broker.Message;

import java.util.IdentityHashMap;
import java.util.Map;

/**
 * @author dengbp
 * @ClassName AbstractProducer
 * @Description 生产者接口适配
 * @date 2019/7/1 5:01 PM
 */
public abstract class AbstractProducer implements IProducer {

    private static Map<String,IProducer> producerCache = new IdentityHashMap();

    @Override
    public void init() {

    }

    @Override
    public void produce(Message message) {

    }

    @Override
    public void destroy() {

    }

    public static IProducer singleProducerAdapter(Class<? extends IProducer> c) throws IllegalAccessException, InstantiationException {
        IProducer producer = producerCache.containsKey(c.getName())?producerCache.get(c.getName()):c.newInstance();
        producerCache.put(c.getName(),producer);
        return producer;
    }
}
