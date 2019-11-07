package com.yr.net.task;

import com.lmax.disruptor.EventFactory;

/**
 * @author dengbp
 * @ClassName DisruptorFactory
 * @Description TODO
 * @date 2019/1/16 1:03 PM
 */
public class DisruptorFactory implements EventFactory<FileData> {

    @Override
    public FileData newInstance() {
        return new FileData();
    }
}
