package com.yr.net.code;

/**
 * @author dengbp
 * @ClassName CodeHandle
 * @Description 编码解码器
 * @date 2019/1/18 9:31 AM
 */
public interface CodeHandle {

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:32 AM 2019/1/18
     * @param message message
     * @return void
     **/
    void encode(Object message);

    /**
     * Description doto
     * @Author dengbp
     * @Date 9:32 AM 2019/1/18
     * @param message message
     * @return void
     **/
    void dicode(Object message);
}
