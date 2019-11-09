package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.device.codec.MsgDecoder;
import com.yr.net.entity.DeviceCustomerRel;
import com.yr.net.entity.DeviceGpsLog;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.*;
import com.yr.net.transfer.broker.Message;
import com.yr.net.transfer.producer.AbstractProducer;
import com.yr.net.transfer.producer.IProducer;
import com.yr.net.session.IoSession;
import com.yr.net.util.DateUtil;
import com.yr.net.util.SpringUtil;
import com.yr.net.util.UUIdGenerator;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.lang3.StringUtils;

import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * @author dengbp
 * @ClassName ParseMessageFilter
 * @Description 解析报文过滤器
 * @date 2019/2/20 2:32 PM
 */
@Slf4j
public class DeviceParseMessageFilter extends IoFilterAdapter {

    private final String SPLIT = ",";
    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method...");
        nextFilter.sessionClosed(session);
    }


    @Override
    public void exceptionCaught(NextFilter nextFilter, IoSession session, Throwable cause) throws Exception {
        cause.printStackTrace();
        log.error(cause.getMessage());
        nextFilter.exceptionCaught(session,cause);
    }

    @Override
    public void messageReceived(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        log.info("receive mesage={}",JSONObject.toJSONString(packet));
        /*ByteBuf in = (ByteBuf) packet.getBody().getPayload();
        byte[] receiveMsgBytes = new byte[in.readableBytes()];
        in.readBytes(receiveMsgBytes);
        final String hexMsg = Hex.encodeHexString(receiveMsgBytes);
        if (hexMsg.length()<2){
            log.warn("异常报文(16进制)：{}",hexMsg);
            return;
        }
        String commandType = hexMsg.substring(0, 2);
        if (StringUtils.equals(PacketType.gps.getCode(),commandType)){
            IProducer producer = AbstractProducer.singleProducerAdapter(GPSProducer.class);
            log.info("producer hashCode={}",producer.hashCode());
            producer.produce(new Message(System.nanoTime(),Message.Type.GPS,receiveMsgBytes.length,receiveMsgBytes));
            log.info("GPS数据包放入kafka队列中:{}", hexMsg);
            Set<Long> subscribers = session.getSubscribers();
            log.info("订阅数={}",subscribers.size());
            if (subscribers.size()>0){
                subscribers.forEach(item-> {
                    try {
                        publish(nextFilter,session,packet,hexMsg,item.toString());
                    } catch (Exception e1) {
                        e1.printStackTrace();
                    }
                });
            }

        } else {
            String msgStr = org.apache.commons.codec.binary.StringUtils.newStringUtf8(receiveMsgBytes);
            log.info("其它数据包:{}", msgStr);
            if(msgStr.contains(SPLIT.concat(PacketType.timeSyn.getCode().concat(SPLIT)))){
                log.info("时间请求包:{}", msgStr);
                Date current = new Date();
                String dateStr = DateUtil.getDate(current,DateUtil.format2).concat(")");
                String sendMsg = msgStr.replace(")",dateStr);
                session.getChannel().writeAndFlush(Unpooled.copiedBuffer(sendMsg, CharsetUtil.UTF_8));
                log.info("时间设置响应包:{}",sendMsg);
            }else {
                log.info("其它数据包:{}", msgStr);
                String[] temp = msgStr.replace("(","").replace(")","").split(",");
                if(temp==null || temp.length==0){
                    log.warn("源数据包[{}]拆分异常,丢弃本包",msgStr);
                }else{
                    long deviceNo = Long.parseLong(temp[0]);
                    DeviceCustomerRelRepository deviceCustomerRelRepository = SpringUtil.getBean(DeviceCustomerRelRepository.class);
                    List<DeviceCustomerRel> entry = deviceCustomerRelRepository.findByDeviceId(deviceNo);
                    if (entry.isEmpty() || entry.get(0).getCustomerId()==null){
                        log.warn("设备号={}，没有找到绑定的用户",deviceNo);
                        return;
                    }
                    Head head = new Head(UUIdGenerator.getId().longValue(),deviceNo,PacketType.commandRes.getCode(),temp[0],entry.get(0).getCustomerId().toString());
                    head.setContentCode("UTF-8");
                    head.setStatusCode(ErrorCode.success.getCode());
                    packet.setHead(head);
                    packet.getBody().setPayload(msgStr);
                    nextFilter.exchange(session,packet);
                }
            }
        }*/
    }

    private void publish(NextFilter nextFilter, IoSession session,AbstractPacket packet,String msgStr,String to) throws Exception {
        DeviceGpsLog deviceGpsLog = MsgDecoder.getInstance().byte2PackageData(msgStr).convertLocationMsg();
        String pgsStr = JSONObject.toJSONString(deviceGpsLog);
        packet.getHead().setFrom(deviceGpsLog.getDeviceId());
        packet.getHead().setTo(to);
        packet.getHead().setType(PacketType.gps.getCode());
        packet.getHead().setContentCode("UTF-8");
        packet.getBody().setPayload(pgsStr);
        log.info("开始发布订阅信息...");
        nextFilter.exchange(session,packet);
    }

    @Override
    public void messageSent(NextFilter nextFilter, IoSession session, AbstractPacket packet) throws Exception {
        log.info("call messageSent[{}] method ...",packet.getBody().getPayload());
        nextFilter.messageSent(session,packet);
    }

    @Override
    public void filterClose(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call filterClose method...");
        nextFilter.filterClose(session);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
