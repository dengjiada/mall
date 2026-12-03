package com.beat.mall.module.sms.controller;

import com.beat.mall.module.sms.service.SmsAsyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feign/sms")
public class SmsAsyncController {
    @Autowired
    private SmsAsyncService smsAsyncService;

    @RequestMapping("/async")
    public void sendSms(@RequestParam("phones") String phones) {
        smsAsyncService.sendSms(phones);
    }
}
