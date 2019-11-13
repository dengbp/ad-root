package com.yr.net;

import com.yr.net.util.IPUtil;

import java.net.SocketException;

/**
 * @author dengbp
 * @ClassName GetLocalIp
 * @Description TODO
 * @date 2019-11-13 16:16
 */
public class GetLocalIp {

    public static void main(String[] args) throws SocketException {
        System.out.println(IPUtil.getRealIp());
    }
}
