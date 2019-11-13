package com.yr.net.packet;

/**
 * Description doto
 * @Author dengbp
 * @Date 11:19 PM 2019/2/21
 * @param 
 * @return 
 **/
public enum PacketType {
	/** app包 */
	auth("001", "认证"),
	heartBeat("002", "心跳"),
	commandReq("003", "指令发送"),
	commandRes("004", "指令响应"),
	gpsReqB("005","订阅gps数据包请求"),
	gpsReqBE("006","取消订阅gps数据包请求"),
	download("013","下载文件响应"),
	playList("009","设置播放列表响应"),
	subtitleList("014","字幕设置响应"),
	background("016","背光设置响应"),
	volume("007","音量设置响应"),
	/** 设备包 */
	gps("24","GPS包"),
	alert("A25","报警包"),
	timeSyn("S52","时间同步");



	PacketType(String code, String name) {
		this.code = code;
		this.name = name;
	}

	public static PacketType getTypeByCode(String code)
	{
		for(PacketType enums : PacketType.values())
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
	public static String getNameByCode(String code)
	{
		for(PacketType enums : PacketType.values())
		{
			if(enums.code.equals(code))
			{
				return enums.name;
			}
		}
		return code + "未定义";
	}

	private String code;

	private String name;

	public String getCode() {
		return code;
	}

	public String getName() {
		return name;
	}
}
