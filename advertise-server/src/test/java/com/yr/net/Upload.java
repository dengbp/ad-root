package com.yr.net;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;

/**
 * @Auther:baiyang
 * @Date:2019-11-28 15:40
 */

public class Upload {

    public static byte[] Conversion() throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] bytes = null;
        try {
            BufferedImage bi;
            File file = new File("/Users/dengbp/Downloads/license模型.jpg");
            bi = ImageIO.read(file);
            ImageIO.write(bi, "jpg", baos);
            bytes= baos.toByteArray();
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
            j.getJSONObject("body").getJSONObject("payload").put("screenshot",Conversion());
            j.getJSONObject("body").getJSONObject("payload").put("filename","2019_11_29_11_19_02_screen.jpg");
            String commond = j.toJSONString();
            return commond+System.getProperty("line.separator");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

}
