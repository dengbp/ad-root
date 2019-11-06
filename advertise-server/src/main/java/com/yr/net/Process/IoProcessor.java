package com.yr.net.Process;


import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Packet;
import com.yr.net.session.IoSession;
import io.netty.channel.Channel;

/**
 * Description 用户读入处理（用于双向链表里）
 * @Author dengbp
 * @Date 3:04 PM 2019/1/16
 * @param
 * @return
 **/
public interface IoProcessor<S extends IoSession> {


    /**
     * Returns <tt>true</tt> if and if only {@link #dispose()} method has
     * been called.  Please note that this method will return <tt>true</tt>
     * even after all the related resources are released.
     */
    boolean isDisposing();

    /**
     * Returns <tt>true</tt> if and if only all resources of this processor
     * have been disposed.
     */
    boolean isDisposed();


    void dispose();


    void write(Channel channel,byte[] message);

    byte[] process();

    void addSendPacket(Packet packet);


}
