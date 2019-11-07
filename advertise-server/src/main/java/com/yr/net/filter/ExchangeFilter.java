package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.device.codec.MsgDecoder;
import com.yr.net.entity.DeviceGpsLog;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.*;
import com.yr.net.session.IoSession;
import com.yr.net.session.SessionFactory;
import com.yr.net.session.*;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import static com.yr.net.packet.PacketType.*;

/**
 * @author dengbp
 * @ClassName exchangeFilter
 * @Description TODO
 * @date 2019/2/25 1:00 AM
 */
@Slf4j
public class ExchangeFilter  extends IoFilterAdapter {
    @Override
    public void exchange(NextFilter nextFilter, IoSession session, AbstractPacket packet) {
        ReceivePacket receivePacket = (ReceivePacket) packet;
        AttributeMap attributeMap = SessionFactory.getAttributeMap();
        Attribute attribute = attributeMap.attr(AttributeKey.valueOf(packet.getHead().getTo()));
        Object channelId = attribute.get();
        if (channelId == null) {
            log.warn("目标终端不存在，id[{}]",receivePacket.getHead().getTo());
            session.unSubscribe(Long.parseLong(packet.getHead().getTo()));
            nextFilter.messageSent(session,(AbstractPacket)AbstractPacket.createFailPacket(packet.getHead().getPacketId(), ErrorCode.target_unknown_error));
            return;
        }
        AbstractIoSession targetSession = SessionFactory.get((String)channelId);
        if (targetSession == null || !targetSession.getChannel().isActive()){
            log.warn("目标终端已断开，id[{}]",receivePacket.getHead().getTo());
            session.unSubscribe(Long.parseLong(packet.getHead().getTo()));
            nextFilter.messageSent(session,(AbstractPacket)AbstractPacket.createFailPacket(packet.getHead().getPacketId(), ErrorCode.target_unLine_error));
            return;
        }
        if (StringUtils.equals(receivePacket.getHead().getType(),gps.getCode())){
            if (StringUtils.equals((String)targetSession.getAttribute(IoSession.REQ_TYPE), gpsReqB.getCode())){
                try {
                    this.exchange(receivePacket,targetSession);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            log.warn("！！！用户已取消订阅，用户id={}",targetSession.getId());
            return;
        }
        if(StringUtils.equals(receivePacket.getHead().getType(),commandReq.getCode())
                ||    StringUtils.equals(receivePacket.getHead().getType(),commandRes.getCode())
        ){
            this.exchange(receivePacket,targetSession);
            return;
        }
        log.error("链路交换失败:{}", JSONObject.toJSONString(packet));
    }

    private void exchange(ReceivePacket receivePacket,AbstractIoSession targetSession){
        SendPacket sendPacket = new SendPacket();
        Body body = new Body(receivePacket.getBody().getPayload());
        sendPacket.setHead(receivePacket.getHead());
        sendPacket.setBody(body);
        targetSession.getProcessor().addSendPacket(sendPacket);
    }
}
