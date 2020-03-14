package com.yr.net.monitor;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.ad.dao.ClickStatisticsMapper;
import com.yr.net.ad.model.ClickStatistics;
import com.yr.net.ad.model.MessageInfoLog;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.Body;
import com.yr.net.packet.Head;
import com.yr.net.packet.PacketType;
import com.yr.net.util.SpringUtil;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author baiyang
 * @version 1.0
 * @date 2020/3/14 9:20 下午
 */
public class ClickTotalListener implements HandleListener<AbstractPacket> {
    @Override
    public void listen(AbstractPacket packet) {
        if (PacketType.clickMessage == PacketType.getTypeByCode(packet.getHead().getType())) {
            Date date = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            ClickStatisticsMapper clickStatisticsMapper = SpringUtil.getBean(ClickStatisticsMapper.class);
            Head head = packet.getHead();
            ClickStatistics clickStatistics = new ClickStatistics();
            Body body = packet.getBody();
            if (body == null) {
                return;
            }
            Object payload = body.getPayload();
            if (payload == null) {
                return;
            }
            JSONObject json = (JSONObject) JSON.toJSON(payload);
            clickStatistics.setClickTotal(json.getInteger("clickVolume"));
            clickStatistics.setDeviceId(Integer.valueOf(head.getSessionID().toString()));
            clickStatistics.setRecordDate(Integer.valueOf(dateFormat.format(date)));
            clickStatisticsMapper.insertSelective(clickStatistics);
        }
    }
}
