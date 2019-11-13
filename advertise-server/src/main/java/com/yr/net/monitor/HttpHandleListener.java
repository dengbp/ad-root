package com.yr.net.monitor;

/**
 * @author dengbp
 * @ClassName Listener
 * @Description TODO
 * @date 2019-11-13 11:53
 */
public interface HttpHandleListener<T> {

    /**
     * Description todo
     * @param t t 
     * @Author dengbp
     * @Date 14:42 2019-11-13
     **/
    void listen(T t);
}
