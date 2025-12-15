package com.controller;

import com.request.RequestData;
import com.service.WechatRebotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WechatRebotController {
    @Autowired
    private WechatRebotService wechatRebotService;
    @PostMapping("/thirdQa")
    public ResponseEntity<?> thirdQa(@RequestBody RequestData data) {
        System.out.println("接收到的参数：" + data);
        wechatRebotService.thirdQa(data);
        return ResponseEntity.ok("{\"message\": \"参数接收成功\"}");

    }
}
