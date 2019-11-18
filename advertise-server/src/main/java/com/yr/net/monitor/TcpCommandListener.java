package com.yr.net.monitor;

import com.yr.net.packet.AbstractPacket;
import lombok.extern.slf4j.Slf4j;

/**
 * @author dengbp
 * @ClassName TcpCommandListener
 * @Description tcp 指令持久化
 * @date 2019-11-18 15:25
 */
@Slf4j
public class TcpCommandListener  implements HandleListener<AbstractPacket> {

    @Override
    public void listen(AbstractPacket packet) {
        //实现入库(只管入库不更新)
    }

}
