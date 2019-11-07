package com.yr.net.server;

import lombok.extern.slf4j.Slf4j;

/**
 * The type app server.
 *
 * @author dengbp
 * @ClassName AppServer
 * @Description app服务
 * @date 2018 /12/15 下午11:39
 */
@Slf4j
public class AppServer extends AbstractServer{

    public AppServer(int port) {
        super(port);
    }
}
