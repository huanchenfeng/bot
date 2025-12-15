package com.service;

import com.request.RequestData;
import org.springframework.stereotype.Service;

@Service
public class WechatRebotService {
    public void thirdQa(RequestData data) {

        System.out.println("接收到的参数：" + data);
    }
}
