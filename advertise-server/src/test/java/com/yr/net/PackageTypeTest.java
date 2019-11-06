package com.yr.net;

import com.yr.net.packet.PacketType;

/**
 * @author dengbp
 * @ClassName PackageTypeTest
 * @Description TODO
 * @date 2019/2/22 2:23 PM
 */
public class PackageTypeTest {

    public static void main(String[] args){
        System.out.println(PacketType.getTypeByCode("24"));
        System.out.println(PacketType.getTypeByCode("24").equals(PacketType.gps.getName()));
    }
}
