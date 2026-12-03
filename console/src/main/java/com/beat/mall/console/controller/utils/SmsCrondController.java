package com.beat.mall.console.controller.utils;

import com.beat.mall.console.feign.sms.SmsCrondClient;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SmsCrondController {

    @Resource
    private SmsCrondClient smsCrondClient;

    @RequestMapping("/smsCrond/send")
    public String sendSms(@RequestParam(value = "phone") String phone) {
        smsCrondClient.insert(phone);
        return "请求已受理，正在后台发送";
    }
}