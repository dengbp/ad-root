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
 * @Description http 指令下发到设备
 * @date 2019-11-13 11:57
 */
@Slf4j
public class HttpCommandListener implements HandleListener<AbstractPacket> {
    private static final String PACKAGE_END="$_$";

    @Override
    public void listen(AbstractPacket packet) {
        List<String> exclude = new ArrayList<>();
        JSONObject payload = (JSONObject)packet.getBody().getPayload();
        if(PacketType.getTypeByCode(packet.getHead().getType()) == null){
            log.warn("不识别报文类型 {}",packet.toString());
            return;
        }
        exclude.add("macAdd");
        exclude.add("type");
        switch (PacketType.getTypeByCode(packet.getHead().getType())) {
            case download:
                dealWithListen(payload,packet,exclude, PacketType.download);
                break;
            case playList:
                dealWithListen(payload,packet,exclude, PacketType.playList);
                break;
            case subtitleList:
                dealWithListen(payload,packet,exclude, PacketType.subtitleList);
                break;
            case background:
                dealWithListen(payload,packet,exclude, PacketType.background);
                break;
            case volume:
                dealWithListen(payload,packet,exclude, PacketType.volume);
                break;
            case play:
                dealWithListen(payload,packet,exclude, PacketType.play);
                break;
            case pause:
                dealWithListen(payload,packet,exclude, PacketType.pause);
                break;
            case reset:
                dealWithListen(payload,packet,exclude, PacketType.reset);
                break;
            case obtainVolume:
                dealWithListen(payload,packet,exclude, PacketType.obtainVolume);
                break;
            case obtainPlayList:
                dealWithListen(payload,packet,exclude, PacketType.obtainPlayList);
                break;
            case obtainVideo:
                dealWithListen(payload,packet,exclude, PacketType.obtainVideo);
                break;
            case deleteVideo:
                dealWithListen(payload,packet,exclude, PacketType.deleteVideo);
                break;
            case obtainSubtitle:
                dealWithListen(payload,packet,exclude, PacketType.obtainSubtitle);
                break;
            case obtainBackground:
                dealWithListen(payload,packet,exclude, PacketType.obtainBackground);
                break;
            case obtainCaptureScreen:
                dealWithListen(payload,packet,exclude, PacketType.obtainCaptureScreen);
                break;
            case software:
                dealWithListen(payload,packet,exclude, PacketType.software);
                break;
            case clickMessage:
                dealWithListen(payload,packet,exclude, PacketType.clickMessage);
                break;
            case sendWifiMessage:
                dealWithListen(payload,packet,exclude, PacketType.sendWifiMessage);
                break;
            case QRCode:
                dealWithListen(payload,packet,exclude, PacketType.QRCode);
                break;
            case setPlayList:
                dealWithListen(payload,packet,exclude, PacketType.setPlayList);
                break;
            case getPlayList:
                dealWithListen(payload,packet,exclude, PacketType.getPlayList);
                break;
            case reDocList:
                dealWithListen(payload,packet,exclude, PacketType.reDocList);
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
            Integer tempFlag = 0;
            tempFlag += getChanel(macAdd,i,list,packet,exclude,type,tempFlag);
         if(tempFlag == 1){
             try {
                 Thread.sleep(60000);
                 log.warn("尝试第二次请求获取Chanel");
                 getChanel(macAdd,i,list,packet,exclude,type,tempFlag);
             } catch (InterruptedException e) {
                 e.printStackTrace();
             }
         }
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
    public Integer getChanel(JSONArray macAdd, int i, List<DeviceInfo> deviceInfoList, AbstractPacket packet, List<String> exclude, PacketType type, Integer tempFlag){
        AttributeMap sessionIdMapChannelId = SessionFactory.getAttributeMap();
        Long id = deviceInfoList.get(0).getId();
        packet.getHead().setSessionID(id);
        Attribute attribute = sessionIdMapChannelId.attr(AttributeKey.valueOf(id.toString()));
        Object channelId = attribute.get();
        if(channelId == null){
            log.warn("设备[{}],sessionId[{}]没有上线",macAdd.get(i).toString(),id);
            return ++tempFlag;
        }
        AbstractIoSession abstractIoSession = SessionFactory.get((String) channelId);
        Channel channel = abstractIoSession.getChannel();
        channel.writeAndFlush(Unpooled.copiedBuffer(JSONObject.toJSONString(buildPacket(packet,exclude,type))+PACKAGE_END, CharsetUtil.UTF_8));
        TcpCommandQueue queue = (TcpCommandQueue) QueueManager.getQueue(QueueManager.QueueType.TCP_COMMAND_QUEUE);
        queue.offer(packet);
        return 0;
    }
}
