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
	gpsReqBE("030","取消订阅gps数据包请求"),
	download("013","logo更新、文件下载等下载"),
	playList("009","设置播放列表下发"),
	subtitleList("014","字幕设置下发"),
	background("016","背光设置下发"),
	volume("007","音量设置下发"),
	play("021","播放下发"),
	pause("022","暂停下发"),
	reset("023","系统复位下发"),
	software("006","软件复位与应答"),
	obtainVolume("008","音量获取下发"),
	obtainPlayList("010","获取播放列表下发"),
	obtainVideo("011","获取当前视频下发"),
	deleteVideo("012","删除视频下发"),
	obtainSubtitle("015","字幕获取下发"),
	obtainBackground("017","背光获取下发"),
	obtainCaptureScreen("019","截屏获取下发"),
	clickMessage("025","点击报文量"),
	wifiMessage("020","终端响应wifi信息"),
	QRCode("024","二维码设置"),
	sendWifiMessage("026","发送WI-FI信息"),
	setPlayList("027"," 半屏播列表设置"),
	getPlayList("028","获取半屏播放列表"),
	reDocList("029","回读文件列表"),
//013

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
