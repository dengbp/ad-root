package com.yr.net.transfer.broker;

import lombok.Data;

/**
 * @author dengbp
 * @ClassName Message
 * @Description TODO
 * @date 2019/7/5 12:42 PM
 */
@Data
public class Message {
    private final long id;
    private final byte type;
    private final int size;
    private final byte[] data;

    public Message(long id, byte type, int size, byte[] data) {
        this.id = id;
        this.type = type;
        this.size = size;
        this.data = data;
    }

    public static final class Type{
        public static final byte GPS = 1;
    }
}
