package com.request;

import lombok.Data;

@Data
public class RequestData {
    //问题文本
    private String spoken;
    //原始问题文本
    private String rawSpoken;
    //发送人名称
    private String receivedName;
    //QA所在群名（群聊）
    private String groupName;
    //QA所在群备注名（群聊）
    private String groupRemark;
    //QA所在房间类型 1=外部群 2=外部联系人 3=内部群 4=内部联系人
    private String roomType;
    //是否@机器人（群聊）
    private String atMe;
    //消息类型 0=未知 1=文本 2=图片 3=语音 5=视频 7=小程序 8=链接 9=文件 13=合并记录 15=带回复文本
    private String textType;
    //图片base64 (png)
    private String fileBase64;
}