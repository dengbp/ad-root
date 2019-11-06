package com.yr.net.task;

import com.lmax.disruptor.EventHandler;
import com.lmax.disruptor.WorkHandler;

/**
 * @author dengbp
 * @ClassName DisruptorConsumer
 * @Description TODO
 * @date 2019/1/16 12:58 PM
 */
public class DisruptorConsumer implements EventHandler<FileData> {

    private static final String FINIDHED = "EOF";


    @Override
    public void onEvent(FileData fileData, long l, boolean b) throws Exception {
        String line = fileData.getLine();
        if (line.equals(FINIDHED)) {
            return;
        }
        // 消费
        String[] arrStr = line.split("\t");
        if (arrStr.length != 2) {
            return;
        }
        int ret = Integer.parseInt(arrStr[0]) + Integer.parseInt(arrStr[1]);
        System.out.println(ret);
    }
}
