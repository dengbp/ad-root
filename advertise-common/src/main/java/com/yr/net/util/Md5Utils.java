package com.yr.net.util;

import org.apache.commons.codec.digest.DigestUtils;

/**
 * MD5加密工具类
 *
 * @author wish918
 * @date 2019-04-28
 */
public class Md5Utils {
    private static String key = "MIGfMA0BiQKBg==//=>";
    /**
     * MD5方法
     *
     * @param text 明文
     * @return 密文
     * @throws Exception
     */
    public static String md5Encode(final String text) throws Exception {
        //加密后的字符串
        String encodeStr = DigestUtils.md5Hex(text + key);
        return encodeStr;
    }

    /**
     * MD5验证方法
     *
     * @param text 明文
     * @param md5  密文
     * @return true/false
     * @throws Exception
     */
    public static boolean verify(final String text, final String md5) throws Exception {
        //根据传入的密钥进行验证
        String md5Text = md5Encode(text);
        if (md5Text.equalsIgnoreCase(md5)) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        try {
            String dd = Md5Utils.md5Encode("123456");
            System.out.println("====myPassWord===>"+dd);
        }catch (Exception ex){

        }
    }
}
