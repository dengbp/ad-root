package com.yr.net.packet;

import com.alibaba.fastjson.JSON;
import lombok.Data;

/**
 * Description 小程序包
 * @Author dengbp
 * @Date 6:53 PM 2019/2/23
 * @param
 * @return
 **/
@Data
public class AbstractPacket implements Packet{


	/** 参见Head*/
	private Head head;
	/** 参见Body */
	private Body body;

	@Override
	public String toString(){
		String packet = JSON.toJSONString(this);
		return packet;
	}

	public Head getHead() {
		return head;
	}

	public void setHead(Head head) {
		this.head = head;
	}

	public Body getBody() {
		return body;
	}

	public void setBody(Body body) {
		this.body = body;
	}

	public static Packet createFailPacket(long packetId,ErrorCode errorCode){
		Head head = new Head();
		head.setStatusCode(errorCode.getCode());
		head.setDesc(errorCode.getDesc());
		Packet packet = new SendPacket();
		((SendPacket) packet).setHead(head);
		return packet;
	}

	public static Packet createSuccessPacket(long packetId){
		Head head = new Head();
		head.setStatusCode(ErrorCode.success.getCode());
		head.setDesc(ErrorCode.success.getDesc());
		Packet packet = new SendPacket();
		((SendPacket)packet).setHead(head);
		return packet;
	}

}
