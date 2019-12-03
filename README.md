# ad-root
Advertising machine service
==
Step 1:
--
    create MySQL database: ad_root; userName: dbuser password:dbuser123@
    Serial number	        Table name	                Description
      1  	                device_info	                device info
      2	                    message_info_log	        message info log

Table creation statement

1.CREATE TABLE `device_info` (  
2.  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',  
3.  `binding_status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '1.未绑定,2.已绑定',  
4.  `online_status` tinyint(4) NOT NULL DEFAULT '1' COMMENT '1.离线 2.在线',  
5.  `binding_time` varchar(14) NOT NULL COMMENT '绑定时间',  
6.  `shop_name` varchar(16) NOT NULL COMMENT '设备名称',  
7.  `shop_address` varchar(16) NOT NULL COMMENT '设备地址',  
8.  `device_version` varchar(8) NOT NULL COMMENT '设备编码',  
9.  `equipment_desc` varchar(32) DEFAULT NULL COMMENT '设备描述',  
10.  `actived` tinyint(4) NOT NULL DEFAULT '1' COMMENT '激活标志 2激活，1 未激活',  
11.  `last_online_time` varchar(14) DEFAULT NULL COMMENT '最后在线时间',  
12.  `create_time` varchar(14) NOT NULL COMMENT '创建时间',  
13.  `update_time` varchar(14) NOT NULL COMMENT '更新时间',  
14.  `create_by_id` bigint(20) NOT NULL COMMENT '创建人id',  
15.  `create_by_name` varchar(16) NOT NULL COMMENT '创建人',  
16.  `status` tinyint(4) NOT NULL COMMENT '删除标志 1 删除，0 未删除',  
17.  `enabled` tinyint(4) DEFAULT NULL COMMENT '是否启用 1启用，0禁用',  
18.  `QRcode_name` varchar(16) DEFAULT NULL COMMENT '二维码名称',  
19.  `mac_add` varchar(32) NOT NULL COMMENT 'mac地址',  
20.  `version` varchar(8) NOT NULL COMMENT '版本号',  
21.  `remark` varchar(128) DEFAULT NULL COMMENT '备注',  
22.  `wifi_name_use` varchar(32) DEFAULT NULL COMMENT '正在使用的wifi名',  
23.  `wifi_name_use_password` varchar(300) DEFAULT NULL COMMENT '正在使用的wifi密码',  
24.  `wifi_name_canusee_one` varchar(32) DEFAULT NULL COMMENT '1号备用的wifi名',  
25.  `wifi_name_canusee_password_one` varchar(300) DEFAULT NULL COMMENT '1号备用wifi密码',  
26.  `wifi_name_canusee_two` varchar(32) DEFAULT NULL COMMENT '2号备用的wifi名',  
27.  `wifi_name_canusee_password_two` varchar(300) DEFAULT NULL COMMENT '2号备用wifi密码',  
28.  `shop_code` varchar(16) NOT NULL DEFAULT '',  
29.  `tip` varchar(50) NOT NULL DEFAULT '',  
30.  PRIMARY KEY (`id`)  
31.) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8 COMMENT='设备信息表';  
32.CREATE TABLE `message_info_log` (  
33.  `message_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',  
34.  `payload` varchar(3000) NOT NULL DEFAULT '' COMMENT '传送包主要信息',  
35.  `type` varchar(14) NOT NULL DEFAULT '-1' COMMENT '类型编码',  
36.  `status_code` varchar(16) NOT NULL DEFAULT '-1' COMMENT '状态码. -1状态为主动请求报文',  
37.  `session_id` varchar(8) NOT NULL COMMENT 'sessionId',  
38.  `packet_id` varchar(20) NOT NULL COMMENT '数据包标识，每个包的标识唯一',  
39.  `seq` varchar(32) DEFAULT NULL COMMENT '应答包之间的标识',  
40.  `content_code` varchar(32) DEFAULT 'UTF-8' COMMENT '编码格式',  
41.  `version` varchar(8) NOT NULL COMMENT '版本号',  
42.  `pack_size` int(10) NOT NULL DEFAULT '0' COMMENT '数据包大小',  
43.  `create_time` varchar(14) NOT NULL COMMENT '创建时间',  
44.  `send_time` varchar(14) NOT NULL COMMENT '发送时间',  
45.  `remark` varchar(128) DEFAULT NULL COMMENT '备注',  
46.  `server_ip` varchar(30) DEFAULT NULL COMMENT '服务器IP',  
47.  PRIMARY KEY (`message_id`)  
) ENGINE=InnoDB AUTO_INCREMENT=54626 DEFAULT CHARSET=utf8 COMMENT='报文记录表';

Step 2:
 change your JDBC
