/*
package com.yr.net.transfer.producer;

import com.yr.net.ApplicationContextProvider;
import com.yr.net.config.PropertiesConfig;
import com.yr.net.transfer.broker.Message;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.KafkaException;
import org.apache.kafka.common.errors.AuthorizationException;
import org.apache.kafka.common.errors.OutOfOrderSequenceException;
import org.apache.kafka.common.errors.ProducerFencedException;
import org.apache.kafka.common.serialization.StringSerializer;

import java.util.Properties;
import java.util.concurrent.*;

*/
/**
 * @author dengbp
 * @ClassName KafkaProducerSample
 * @Description TODO
 * @date 2019/6/24 11:13 PM
 *//*

@Slf4j
public class GPSProducer extends AbstractProducer{
    private String servers;
    private String transactionalId = "gps-transactional-id";
    private String gpsTopic;
    private static TransferQueue<Message> gpsQueue = new LinkedTransferQueue();
    static final int NCPUS = Runtime.getRuntime().availableProcessors();
    private final ExecutorService executor;
    private Producer<String, String> producer;

    public GPSProducer() {
        this.init();
        executor = new ThreadPoolExecutor(NCPUS,NCPUS+1,3000, TimeUnit.MILLISECONDS,new LinkedBlockingQueue(),new BlockingRejectedExecutionHandler());
    }


    @Override
    public void produce(Message msg){
        if (!this.checkAttribute()){
            return;
        }
        try {
            gpsQueue.put(msg);
            executor.execute(this::send);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void send(){
        producer.initTransactions();
        for (;;){
            try {
                Message message = gpsQueue.take();
                producer.beginTransaction();
                producer.send(new ProducerRecord("gpsTopic", message.getId(), message));
                producer.commitTransaction();
            } catch (ProducerFencedException | OutOfOrderSequenceException | AuthorizationException e) {
                // We can't recover from these exceptions, so our only option is to close the producer and exit.
                producer.close();
            } catch (KafkaException e) {
                // For all other exceptions, just abort the transaction and try again.
                producer.abortTransaction();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void init() {
        PropertiesConfig propertiesConfig = (PropertiesConfig) ApplicationContextProvider.getBean("propertiesConfig");
        if (propertiesConfig==null){
            return;
        }
        log.info("begin init producer...");
        servers = propertiesConfig.getKafkaInfo().getServers();
        gpsTopic = propertiesConfig.getKafkaInfo().getGPSTopic();
        Properties props = new Properties();
        props.put("bootstrap.servers", servers);
        props.put("transactional.id", transactionalId);
        producer = new KafkaProducer<>(props, new StringSerializer(), new StringSerializer());
    }

    private boolean checkAttribute(){
        if (StringUtils.isBlank(servers)){
            log.error("property servers is null");
            return false;
        }
        if (StringUtils.isBlank(gpsTopic)) {
            log.error("property gpsTopic is null");
            return false;
        }
        return true;
    }

    */
/**
     * Description 等有空间把消息放回队列
     * @Author dengbp
     * @Date 10:21 PM 2019/7/9
     * @param
     * @return
     **//*

    private class BlockingRejectedExecutionHandler implements RejectedExecutionHandler {

        @Override public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            try {
                if (executor.isShutdown()){
                    throw new RejectedExecutionException();
                }
                else{
                    executor.getQueue().put(r);
                }
            }
            catch (InterruptedException ignored) {
                log.warn("Working thread was interrupted while loading data.");

                Thread.currentThread().interrupt();
            }
        }
    }
}
*/
