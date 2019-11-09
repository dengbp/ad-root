package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.yr.net.device.codec.MsgDecoder;
import com.yr.net.entity.DeviceGpsLog;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.ErrorCode;
import com.yr.net.packet.PacketType;
import com.yr.net.packet.SendPacket;
import com.yr.net.session.IoSession;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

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
        switch (PacketType.getTypeByCode(packet.getHead().getType())) {
            case auth:
                packet.getHead().setSessionID("1001");
                packet.getHead().setStatusCode(ErrorCode.success.getCode());
                packet.getBody().setPayload("");
                String authResp = JSONObject.toJSONString(packet);
                session.getChannel().writeAndFlush(Unpooled.copiedBuffer(authResp, CharsetUtil.UTF_8));
                log.info("认证成功响应:{}",authResp);
                break;
            case heartBeat:
                log.info("received heart-beat from client:{}", JSONObject.toJSON(packet));
                break;
            case commandReq:
                if (!session.isClosing()) {
                    nextFilter.exchange(session, packet);
                }
                break;
            case gpsReqB:
                session.setAttribute(IoSession.REQ_TYPE, packet.getHead().getType());
                //subscribe(packet);
                break;
            case gpsReqBE:
//                this.addAttribute(session,IoSession.REQ_TYPE,packet.getHead().getType());
//                unSubscribe(packet);
                break;
            default:
                log.warn("认证成功后只处理指令和跳的数据包:{}", packet);
                SendPacket sendPacket = (SendPacket) AbstractPacket.createFailPacket(packet.getHead().getPacketId(), ErrorCode.packet_type_error);
                nextFilter.messageSent(session, sendPacket);
        }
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
