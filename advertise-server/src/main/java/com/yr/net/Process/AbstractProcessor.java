package com.yr.net.Process;

import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Packet;
import com.yr.net.session.IoSession;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.LinkedBlockingQueue;

/**
 * @author dengbp
 * @ClassName AbstractProcessor
 * @Description TODO
 * @date 2019/1/15 9:36 AM
 */
@Slf4j
public abstract class AbstractProcessor implements IoProcessor{

    private LinkedBlockingQueue<Packet> sendQueue = new LinkedBlockingQueue<>();



    @Override
    public boolean isDisposing() {
        return false;
    }

    @Override
    public boolean isDisposed() {
        return false;
    }

    @Override
    public void dispose() {

    }


    public LinkedBlockingQueue<Packet> getSendQueue() {
        return sendQueue;
    }

    public void setSendQueue(LinkedBlockingQueue<Packet> sendQueue) {
        this.sendQueue = sendQueue;
    }

    @Override
    public void addSendPacket(Packet packet) {
        this.sendQueue.offer(packet);
    }
}
