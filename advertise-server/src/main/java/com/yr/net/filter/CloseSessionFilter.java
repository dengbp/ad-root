package com.yr.net.filter;

import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.session.IoSession;
import com.yr.net.session.SessionFactory;
import com.yr.net.session.SessionMap;
import lombok.extern.slf4j.Slf4j;

/**
 * @author dengbp
 * @ClassName CloseSessionFilter
 * @Description TODO
 * @date 2019/3/8 10:59 AM
 */
@Slf4j
public class CloseSessionFilter extends IoFilterAdapter {

    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        session.getChannel().close();
        SessionFactory.remove(session.getChannel().id().asLongText());
    }

}
