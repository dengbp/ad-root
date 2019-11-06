package com.yr.net.filter;

import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.session.IoSession;
import lombok.extern.slf4j.Slf4j;

/**
 * @author dengbp
 * @ClassName KeepAliveFilter
 * @Description 心跳包过滤器
 * @date 2019/2/20 2:33 PM
 */
@Slf4j
public class KeepAliveFilter  extends IoFilterAdapter {

}
