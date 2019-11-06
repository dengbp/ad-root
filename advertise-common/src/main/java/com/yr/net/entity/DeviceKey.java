package com.yr.net.entity;

import lombok.Data;
import org.apache.ignite.cache.query.annotations.QuerySqlField;
import org.jetbrains.annotations.NotNull;

import java.io.Serializable;

/**
 * @author dengbp
 * @ClassName DeviceKey
 * @Description TODO
 * @date 2019/2/10 2:49 AM
 */
@Data
public class DeviceKey implements Serializable,Comparable<DeviceKey> {

    @QuerySqlField
    private Long deviceId;

    /** 1.控制类GPS,2.传统类GPS */
    @QuerySqlField
    private Byte deviceType;

    public DeviceKey(Long deviceId, Byte deviceType) {
        this.deviceId = deviceId;
        this.deviceType = deviceType;
    }


    @Override
    public int compareTo(@NotNull DeviceKey per){
        if(this.deviceId>per.deviceId){
            return 1 ;
        }else if(this.deviceId<per.deviceId){
            return -1 ;
        }else{
            return 0 ;
        }
    }
}
