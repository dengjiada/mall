package com.beat.mall.console.feign.sms;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "module", contextId = "smsAsyncClient", path = "/feign/sms")
public interface SmsAsyncClient {
    @RequestMapping("/async")
    void sendSms(@RequestParam("phones") String phones);
}
