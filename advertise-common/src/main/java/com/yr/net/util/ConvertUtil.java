package com.yr.net.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class ConvertUtil {
    public static byte[] hexString2Bytes(String hexString) {
        if (isSpace(hexString)) {
            return null;
        } else {
            int len = hexString.length();
            if (len % 2 != 0) {
                hexString = "0" + hexString;
                ++len;
            }

            char[] hexBytes = hexString.toUpperCase().toCharArray();
            byte[] ret = new byte[len >> 1];

            for (int i = 0; i < len; i += 2) {
                ret[i >> 1] = (byte) (hex2Int(hexBytes[i]) << 4 | hex2Int(hexBytes[i + 1]));
            }

            return ret;
        }
    }

    private static int hex2Int(char hexChar) {
        if (hexChar >= '0' && hexChar <= '9') {
            return hexChar - 48;
        } else if (hexChar >= 'A' && hexChar <= 'F') {
            return hexChar - 65 + 10;
        } else {
            throw new IllegalArgumentException();
        }
    }

    private static boolean isSpace(String s) {
        if (s == null) {
            return true;
        } else {
            int i = 0;

            for (int len = s.length(); i < len; ++i) {
                if (!Character.isWhitespace(s.charAt(i))) {
                    return false;
                }
            }

            return true;
        }
    }

    public static byte[] readFile2(File file) {
        if (file.isFile()) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            byte[] bytes = null;
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                int i = 0;
                byte[] temp = new byte[1024];
                while ((i = fileInputStream.read(temp)) != -1) {
                    baos.write(temp, 0, i);
                }
                bytes = baos.toByteArray();
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                try {
                    baos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return bytes;
        } else {
            System.out.println("文件不存在！");
        }
        return null;
    }
}
