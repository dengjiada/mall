package com.beat.mall.console.feign.sms;

import com.beat.mall.common.entity.sms.SmsNotify;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "module", contextId = "smsNotifyClient", path = "/feign/sms")
public interface SmsNotifyClient {
    @RequestMapping("/info")
    SmsNotify getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    SmsNotify extractById(@RequestParam("id") Long id);

    @PutMapping("/update")
    Long update(@RequestBody SmsNotify entity);

    @PostMapping("/create")
    Long insert(@RequestBody SmsNotify entity);

    @RequestMapping("/delete")
    int delete(@RequestParam("id") Long id);

    @RequestMapping("/list")
    List<SmsNotify> getAll();

    @RequestMapping("/send")
    boolean sendSms(@RequestParam("phone") String phone);
}
