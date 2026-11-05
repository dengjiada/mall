package com.beat.mall.console.controller.utils;

import com.beat.mall.module.sms.service.SmsCrondService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SmsCrondController {

    @Resource
    private SmsCrondService service;

    @RequestMapping("/smsCrond/send")
    public String sendSms(@RequestParam(value = "phone") String phone){
        service.insert(phone);
        return "请求已受理，正在后台发送";
    }
}