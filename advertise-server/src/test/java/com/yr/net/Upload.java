package com.yr.net;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.device.codec.MsgDecoder;
import com.yr.net.util.ConvertUtil;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;

/**
 * @Auther:baiyang
 * @Date:2019-11-28 15:40
 */

public class Upload {
    public final static String PACKAGE_END="$_$";
    public static byte[] Conversion() throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] bytes = null;
        try {
            BufferedImage bi;
            File file = new File("/Users/dengbp/Downloads/sysc.jpg");
            FileInputStream fileInputStream = new FileInputStream(file);
            int  i = 0;
            byte[] temp = new byte[1024];
            while ((i = fileInputStream.read(temp))!= -1){
                baos.write(temp,0,i);
            }
            bytes = baos.toByteArray();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            baos.close();
        }
        return bytes;
    }

    public static String screenshot() {
        try {
            String reqStr = "{\"head\":{\"sessionID\":\"\",\"seq\":0,\"packetId\":301753153160876032,\"packetSize\":0,\"time\":\"20190309135600\",\"statusCode\":\"200\",\"type\":\"019\",\"contentCode\":\"UTF-8\",\"version\":\"v1.0\"},\"body\":{\"payload\":{\"Screenshot\":\"\"}}}";

            JSONObject j = (JSONObject) JSON.parse(reqStr);
            String hex = MsgDecoder.parseBytes2Hex(Conversion());
            j.getJSONObject("body").getJSONObject("payload").put("screenshot",hex);
            j.getJSONObject("body").getJSONObject("payload").put("filename","2019_11_29_11_1442_1222_screen.png");
            String commond = j.toJSONString();
            return commond+PACKAGE_END;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
