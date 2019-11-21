package com.yr.net.monitor;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.model.DeviceInfo;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.PacketType;
import com.yr.net.queue.QueueManager;
import com.yr.net.queue.TcpCommandQueue;
import com.yr.net.session.AbstractIoSession;
import com.yr.net.session.SessionFactory;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.AttributeMap;
import io.netty.util.CharsetUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

/**
 * @author dengbp
 * @ClassName AdHttpMessgeListener
 * @Description TODO
 * @date 2019-11-13 11:57
 */
@Slf4j
public class HttpCommandListener implements HandleListener<AbstractPacket> {

    @Override
    public void listen(AbstractPacket packet) {
        List<String> exclude = new ArrayList<>();
        JSONObject payload = (JSONObject)packet.getBody().getPayload();
        if(PacketType.getTypeByCode(packet.getHead().getType()) == null){
            log.warn("不识别报文类型 {}",packet.toString());
            return;
        }
        switch (PacketType.getTypeByCode(packet.getHead().getType())) {
            case download:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.download);
                break;
            case playList:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.playList);
                break;
            case subtitleList:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.subtitleList);
                break;
            case background:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.background);
                break;
            case volume:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.volume);
                break;
            case play:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.play);
                break;
            case pause:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.pause);
                break;
            case reset:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.reset);
                break;
            case obtainVolume:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.obtainVolume);
                break;
            case obtainPlayList:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.obtainPlayList);
                break;
            case obtainVideo:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.obtainVideo);
                break;
            case deleteVideo:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.deleteVideo);
                break;
            case obtainSubtitle:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.obtainSubtitle);
                break;
            case obtainBackground:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.obtainBackground);
                break;
            case obtainCaptureScreen:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.obtainCaptureScreen);
                break;
            case software:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.software);
                break;
            case clickMessage:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.clickMessage);
                break;
            case sendWifiMessage:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.sendWifiMessage);
                break;
            case QRCode:
                exclude.clear();
                exclude.add("macAdd");
                exclude.add("type");
                dealWithListen(payload,packet,exclude, PacketType.QRCode);
                break;
                default:
                    log.warn("unavailable packet[{}]",packet.toString());
                    break;
        }
    }


    /**
     * @param payload body信息
     * @param packet  packet信息包
     * @param exclude 需要被移除的key信息 不希望设备接收的信息
     * @param type 对应编码
     */
    public void dealWithListen(JSONObject payload,AbstractPacket packet,List<String> exclude, PacketType type){
        JSONArray macAdd = payload.getJSONArray("macAdd");
        for(int i = 0; i < macAdd.size();i++ ) {
            List<DeviceInfo> list = this.getDevices(macAdd,i);
            if(list.size() < 1){
                log.warn("设备[{}]不存在或已弃用",macAdd.get(i).toString());
                continue;
            }
         getChanel(macAdd,i,list,packet,exclude,type);
        }
    }

    /**
     * 获取通道信息 参数参考AdHttpMessgeListener.dealWithListen
     * @param macAdd
     * @param i
     * @param deviceInfoList
     * @param packet
     * @param exclude
     * @param type
     */
    public void getChanel(JSONArray macAdd, int i, List<DeviceInfo> deviceInfoList, AbstractPacket packet, List<String> exclude, PacketType type){
        AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
        Long id = deviceInfoList.get(0).getId();
        packet.getHead().setSessionID(id);
        Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(id.toString()));
        Object channelId = attribute.get();
        if(channelId == null){
            log.warn("设备[{}]没有上线",macAdd.get(i).toString());
            return;
        }
        AbstractIoSession abstractIoSession = SessionFactory.get((String) channelId);
        Channel channel = abstractIoSession.getChannel();
        channel.writeAndFlush(Unpooled.copiedBuffer(JSONObject.toJSONString(buildPacket(packet,exclude,type)), CharsetUtil.UTF_8));
        TcpCommandQueue queue = (TcpCommandQueue) QueueManager.getQueue(QueueManager.QueueType.TCP_COMMAND_QUEUE);
        queue.offer(packet);
    }
}
