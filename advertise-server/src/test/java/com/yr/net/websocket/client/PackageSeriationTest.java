package com.yr.net.websocket.client;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.yr.net.packet.*;
import com.yr.net.util.UUIdGenerator;
import org.apache.commons.codec.binary.StringUtils;

/**
 * @author dengbp
 * @ClassName PackageSeriationTest
 * @Description TODO
 * @date 2019/3/5 7:59 PM
 */
public class PackageSeriationTest {

    public static void main(String[] args){
        SendPacket sendPacket = new SendPacket();
        Head head = new Head(UUIdGenerator.getId(),1L, PacketType.commandReq.getCode(),"13530051353","6182000671");
        sendPacket.setHead(head);
        Body body = new Body("(6182000671,2,S05,129,0,1)");
        sendPacket.setBody(body);
        System.out.println("请求报文格式(客户端发送查询车主手机号指令)："+ JSONObject.toJSONString(sendPacket));

        ReceivePacket receivePacket = new ReceivePacket();

        Head head1 = new Head(UUIdGenerator.getId(),6182000671L,PacketType.commandRes.getCode(),"6182000671","1");
        receivePacket.setHead(head1);
        Body body1 = new Body("(6182000671,2,S05,129, 1,13999998888)");
        receivePacket.setBody(body1);
        System.out.println("响应报文指令(设备接收到指令后响应给小程序的指令)："+ JSONObject.toJSONString(receivePacket));

        /** ------------------------------ */

        String receiveMsg = "{\"body\":{\"payload\":\"(6081118888,2,S05,129,0,1)\"},\"head\":{\"from\":\"1\",\"id\":1,\"length\":0,\"packetId\":301338434243530752,\"packetSize\":0,\"time\":0,\"to\":\"6182000671\",\"type\":\"003\"}}";
        AbstractPacket packet =JSONObject.parseObject(receiveMsg,ReceivePacket.class);
        System.out.println("from:"+packet.getHead().getFrom()+
                ",to:"+packet.getHead().getTo()+
                ",body:"+packet.getBody().getPayload());


        String jsonStr = "{\"body\":{\"payload\":\"\"},\"head\":{\"from\":\"1\",\"id\":1,\"length\":0,\"packetId\":301753153160876032,\"packetSize\":0,\"time\":\"20190309135600\",\"to\":\"6182000671\",\"type\":\"001\"}}";

        AbstractPacket abstractPacket = JSONObject.parseObject(jsonStr,ReceivePacket.class);
        System.out.println(abstractPacket.getHead().getId());

    }
}
