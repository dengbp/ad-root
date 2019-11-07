package com.yr.net;

import com.yr.net.util.DateUtil;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * @author dengbp
 * @ClassName PackageTest
 * @Description TODO
 * @date 2019/2/22 1:52 PM
 */
public class PackageTest {

    public static void main(String[] args){
        String sendMsg = "(6081118888,2,S52,123)";
        Date current = new Date();
        String dateStr = DateUtil.getDate(current,DateUtil.format2).concat(")");
        sendMsg = sendMsg.replace(")",dateStr);
        System.out.println(sendMsg);
        System.out.println(sendMsg.replace("(","").replace(")","").split(",").length);

    }
}
