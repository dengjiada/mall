package com.beat.mall.console.controller.utils;

import com.beat.mall.console.feign.sms.SmsAsyncClient;
import com.beat.mall.console.feign.sms.SmsNotifyClient;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SmsNotifyController {

    @Resource
    private SmsNotifyClient smsNotifyClient;

    @Autowired
    private SmsAsyncClient smsAsyncClient;

    @RequestMapping("/sms/send")
    public String sendSms(@RequestParam(value = "phone") String phone) {
        boolean success = smsNotifyClient.sendSms(phone);
        return success ? "发送成功" : "发送失败";
    }

    @RequestMapping("/sms/send1")
    public String sendSms1(@RequestParam(value = "phone") String phone) {
        smsAsyncClient.sendSms(phone);
        return "请求已受理，正在后台发送";
    }

}