package com.yr.net.packet;

import lombok.Data;

/**
 * @author dengbp
 * @ClassName Body
 * @Description TODO
 * @date 2019/2/22 12:45 AM
 */
@Data
public class Body{
    /** 指令内容(原始内容)，没有填空（如认证包和心跳包）*/
    private Object payload;

    public Body(Object payload) {
        this.payload = payload;
    }
    public Body() {
    }
}
