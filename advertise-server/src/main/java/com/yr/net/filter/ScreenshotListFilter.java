package com.yr.net.filter;

import com.alibaba.fastjson.JSONObject;
import com.google.common.io.Files;
import com.yr.net.ApplicationContextProvider;
import com.yr.net.config.PropertiesConfig;
import com.yr.net.filterchain.IoFilterAdapter;
import com.yr.net.filterchain.NextFilter;
import com.yr.net.packet.AbstractPacket;
import com.yr.net.packet.PacketType;
import com.yr.net.session.IoSession;
import com.yr.net.util.ConvertUtil;
import com.yr.net.util.DateUtil;
import lombok.extern.slf4j.Slf4j;

import javax.imageio.ImageIO;
import javax.imageio.stream.FileImageOutputStream;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.util.Date;

/**
 * Description 截屏上传处理
 * @Author dengbp
 * @Date 10:57 2019-11-29
 **/
@Slf4j
public class ScreenshotListFilter extends IoFilterAdapter {
    @Override
    public void sessionClosed(NextFilter nextFilter, IoSession session) throws Exception {
        log.info("call sessionClosed method... ScreenshotListFilter");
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
        if(PacketType.obtainCaptureScreen == PacketType.getTypeByCode(packet.getHead().getType())){
            if(packet.getBody().getPayload()!=null){
                JSONObject payload = (JSONObject)packet.getBody().getPayload();
                String screenshot = payload.getString("screenshot");
                byte[] bytes = ConvertUtil.hexString2Bytes(screenshot);
                String filename = (String) payload.get("filename");
                ByteArrayInputStream bais = new ByteArrayInputStream(bytes);
                BufferedImage bi1 =ImageIO.read(bais);
                PropertiesConfig propertiesConfig = (PropertiesConfig) ApplicationContextProvider.getBean("propertiesConfig");
                String path = propertiesConfig.getScreen_shot_url().concat("/").concat(DateUtil.format3(new Date()));
                File w2 = new File(path); // 创建文件夹
                File file = new File(path.concat("/").concat(filename)); //
                if (!w2.exists()){
                    w2.mkdir();
                }
                ImageIO.write(bi1, "png", file);//不管输出什么格式图片，此处不需改动
                bais.close();
            }else {
                log.warn("Screenshot is null");
            }
        }
        nextFilter.messageReceived(session, packet);
    }
}
