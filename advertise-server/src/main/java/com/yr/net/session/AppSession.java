package com.yr.net.session;

import com.yr.net.Process.IoProcessor;
import com.yr.net.filterchain.DefaultIoFilterChain;
import com.yr.net.filterchain.IoFilterChain;
import com.yr.net.handle.IoHandler;
import com.yr.net.handle.SessionHandler;
import io.netty.channel.Channel;
import lombok.extern.slf4j.Slf4j;

import java.net.SocketAddress;
import java.util.concurrent.*;

/**
 * @author dengbp
 * @ClassName AppSession
 * @Description app session
 * @date 2019/1/15 9:49 AM
 */
@Slf4j
public class AppSession extends AbstractIoSession{

    /**
     * Description the processor processing this session
     **/
    private final IoProcessor<AppSession> processor;

    private final IoFilterChain filterChain = new DefaultIoFilterChain(this);

    private static final int PROCESS_THREAD_NUM = 1;
    private final ExecutorService executor;

    protected AppSession(SessionHandler handler, IoProcessor<AppSession> processor, Channel channel, long creationTime) {
        super(handler, channel, creationTime);
        executor = new ThreadPoolExecutor(PROCESS_THREAD_NUM, PROCESS_THREAD_NUM+1, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<Runnable>(),new ThreadPoolExecutor.DiscardOldestPolicy());
        this.processor = processor;
        executor.execute(()->{
            for (;;){
                byte[] message = this.processor.process();
                this.processor.write(this.getChannel(),message);
            }
        });
    }

    @Override
    public IoFilterChain getFilterChain() {
        return filterChain;
    }
    @Override
    public IoProcessor<AppSession> getProcessor() {
        return processor;
    }

    @Override
    public void cleanSubscribers() {
        //do something
    }
}
