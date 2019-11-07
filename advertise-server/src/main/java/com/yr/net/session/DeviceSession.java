package com.yr.net.session;

import com.yr.net.Process.IoProcessor;
import com.yr.net.filterchain.DefaultIoFilterChain;
import com.yr.net.filterchain.IoFilterChain;
import com.yr.net.handle.IoHandler;
import com.yr.net.handle.SessionHandler;
import io.netty.channel.Channel;
import lombok.extern.slf4j.Slf4j;

import java.net.SocketAddress;
import java.util.Set;
import java.util.concurrent.*;

/**
 * @author dengbp
 * @ClassName DeviceSession
 * @Description 设备session
 * @date 2019/1/15 9:50 AM
 */
@Slf4j
public class DeviceSession extends AbstractIoSession{
    /**
     * Description the processor processing this session
     **/
    private final IoProcessor<DeviceSession> processor;
    private final IoFilterChain filterChain = new DefaultIoFilterChain(this);
    private static final int PROCESS_THREAD_NUM = 1;
    private final ExecutorService executor;
    /** 订阅者sessionId */
    private Set<Long> subscribers = new ConcurrentSkipListSet();

    protected DeviceSession(SessionHandler handler,IoProcessor<DeviceSession> processor, Channel channel,long creationTime) {
        super(handler,channel, creationTime);
        this.processor = processor;
        executor = new ThreadPoolExecutor(PROCESS_THREAD_NUM, PROCESS_THREAD_NUM+1, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue<Runnable>(),new ThreadPoolExecutor.DiscardOldestPolicy());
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
    public Set<Long> getSubscribers() {
        return subscribers;
    }

    @Override
    public void cleanSubscribers() {
        subscribers = null;
    }

    @Override
    public void subscribe(Long sessionId) {
        subscribers.add(sessionId);
    }

    @Override
    public void unSubscribe(Long sessionId) {
        subscribers.remove(sessionId);
    }

    @Override
    public IoProcessor<DeviceSession> getProcessor() {
        return processor;
    }


}
