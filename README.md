# ad-root
Advertising machine service
==
Step 1:
--
    create MySQL database: ad_root; userName: dbuser password:dbuser123@
    Serial number	        Table name	                Description
      1  	                device_info	                device info
      2	             message_info_log	              message info log

Table creation statement

CREATE TABLE `device_info` (  
  <br>`id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  <br>`binding_status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '1.未绑定,2.已绑定',
  <br>`online_status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '1.离线 2.在线',
  <br>`binding_time` varchar(14) NOT NULL COMMENT '绑定时间',   
  `shop_name` varchar(16) NOT NULL COMMENT '设备名称',  
  `shop_address` varchar(16) NOT NULL COMMENT '设备地址',   
  `device_version` varchar(8) NOT NULL COMMENT '设备编码',
  <br>`equipment_desc` varchar(32) DEFAULT NULL COMMENT '设备描述',
  <br>`actived` tinyint(4) NOT NULL DEFAULT '1' COMMENT '激活标志 2激活，1 未激活',
  <br>`last_online_time` varchar(14) DEFAULT NULL COMMENT '最后在线时间',
  <br>`create_time` varchar(14) NOT NULL COMMENT '创建时间',    
  `update_time` varchar(14) NOT NULL COMMENT '更新时间',
  <br>`create_by_id` bigint(20) NOT NULL COMMENT '创建人id',
  <br>`create_by_name` varchar(16) NOT NULL COMMENT '创建人',    
  <br>`status` tinyint(4) NOT NULL COMMENT '删除标志 1 删除，0 未删除',           
  <br>`enabled` tinyint(4) DEFAULT NULL COMMENT '是否启用 1启用，0禁用',        
  <br>`QRcode_name` varchar(16) DEFAULT NULL COMMENT '二维码名称',    
  <br>`mac_add` varchar(32) NOT NULL COMMENT 'mac地址',    
  <br>`version` varchar(8) NOT NULL COMMENT '版本号',    
  <br>`remark` varchar(128) DEFAULT NULL COMMENT '备注',   
  <br>`wifi_name_use` varchar(32) DEFAULT NULL COMMENT '正在使用的wifi名', 
  <br>`wifi_name_use_password` varchar(300) DEFAULT NULL COMMENT '正在使用的wifi密码',
  <br>`wifi_name_canusee_one` varchar(32) DEFAULT NULL COMMENT '1号备用的wifi名',
  <br>`wifi_name_canusee_password_one` varchar(300) DEFAULT NULL COMMENT '1号备用wifi密码', 
  <br>`wifi_name_canusee_two` varchar(32) DEFAULT NULL COMMENT '2号备用的wifi名',
  <br>`wifi_name_canusee_password_two` varchar(300) DEFAULT NULL COMMENT '2号备用wifi密码',
  <br>`shop_code` varchar(16) NOT NULL DEFAULT '',
  <br>`tip` varchar(50) NOT NULL DEFAULT '',
  <br>PRIMARY KEY (`id`)  
<br>) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='设备信息表'; 
<br>CREATE TABLE `message_info_log` ( 
  <br>`message_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID', 
  <br>`payload` varchar(3000) NOT NULL DEFAULT '' COMMENT '传送包主要信息',
  <br>`type` varchar(14) NOT NULL DEFAULT '-1' COMMENT '类型编码',  
  <br>`status_code` varchar(16) NOT NULL DEFAULT '-1' COMMENT '状态码. -1状态为主动请求报文',
  <br>`session_id` varchar(8) NOT NULL COMMENT 'sessionId',  
  <br>`packet_id` varchar(20) NOT NULL COMMENT '数据包标识，每个包的标识唯一',
  <br>`seq` varchar(32) DEFAULT NULL COMMENT '应答包之间的标识', 
  <br>`content_code` varchar(32) DEFAULT 'UTF-8' COMMENT '编码格式', 
  <br>`version` varchar(8) NOT NULL COMMENT '版本号', 
  <br>`pack_size` int(10) NOT NULL DEFAULT '0' COMMENT '数据包大小', 
  <br>`create_time` varchar(14) NOT NULL COMMENT '创建时间', 
  <br>`send_time` varchar(14) NOT NULL COMMENT '发送时间', 
  <br>`remark` varchar(128) DEFAULT NULL COMMENT '备注', 
  <br>`server_ip` varchar(30) DEFAULT NULL COMMENT '服务器IP',  
  <br>PRIMARY KEY (`message_id`)  
<br>) ENGINE=InnoDB AUTO_INCREMENT=54626 DEFAULT CHARSET=utf8 COMMENT='报文记录表';

Step 2:
--
 change your JDBC

![image-20191204171952830](/Users/baiyang/Library/Application Support/typora-user-images/image-20191204171952830.png)



![image-20191204172109525](/Users/baiyang/Library/Application Support/typora-user-images/image-20191204172109525.png)



![image-20191204172322085](/Users/baiyang/Library/Application Support/typora-user-images/image-20191204172322085.png)



KafkaInfo.servers: server IP:port;    

Screen_shot_url: your want save photo server Absolute path;



Step 3:

-----

Package ad-root;

Move  ad-root/advertise-server/target/advertise-server-1.0-SNAPSHOT.jar in your server;

```linux
tar -zxvf advertise-server-1.0-SNAPSHOT.jar
```

![image-20191204173326158](/Users/baiyang/Library/Application Support/typora-user-images/image-20191204173326158.png)

than input the command

```linux
advertise-server-1.0-SNAPSHOT/bin/startup.sh
```

