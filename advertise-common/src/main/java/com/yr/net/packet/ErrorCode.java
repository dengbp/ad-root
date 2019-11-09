package com.yr.net.packet;

/**
 * 返回编码信息
 * All rights Reserved, Designed By HQYG
 * <pre>
 * Copyright:  Copyright(C) 2018
 * Company:    HQYG.
 * @Author:     dengbp
 * @CreateDate: 2018/5/4
 * </pre>
 * <p>
 * </p>
 */
public enum ErrorCode {

    success("200","成功"),
    packet_format_error("001","报文格式错误"),
    target_unknown_error("002", "没有该终端"),
    target_unLine_error("003", "该终端不在线"),
    packet_type_error("004", "认证成功后只处理指令和跳的数据包"),
    auth_packet_type_error("005", "认证失败,认证包类型错误(关闭连接)"),
    auth_unregistered_error("401", "认证失败,用户未注册(关闭连接)");


    ErrorCode(String code, String desc) {
		this.code = code;
		this.desc = desc;
    };


    public static ErrorCode getTypeByCode(String code)
    {
        for(ErrorCode enums : ErrorCode.values())
        {
            if(enums.code.equals(code))
            {
                return enums;
            }
        }
        return null;
    }

    /**
     * 根据Code获取Value
     *
     * @param code 键
     * @return 值
     */
    public static String getDescByCode(String code)
    {
        for(ErrorCode enums : ErrorCode.values())
        {
            if(enums.code.equals(code))
            {
                return enums.desc;
            }
        }
        return code + "未定义";
    }

    private String code;

    private String desc;

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
