package com.beat.mall.module.sms.controller;

import com.beat.mall.common.entity.product.Product;
import com.beat.mall.common.entity.sms.SmsNotify;
import com.beat.mall.module.sms.service.SmsNotifyService;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feign/sms")
public class SmsNotifyController {
    @Autowired
    private SmsNotifyService smsNotifyService;

    @RequestMapping("/info")
    public SmsNotify getById(@RequestParam("id") Long id) {
        return smsNotifyService.getById(id);
    }

    @RequestMapping("/detail")
    public SmsNotify extractById(@RequestParam("id") Long id) {
        return smsNotifyService.extractById(id);
    }

    @PutMapping("/update")
    public Long update(@RequestBody SmsNotify entity) {
        return smsNotifyService.update(entity);
    }

    @PostMapping("/create")
    public Long insert(@RequestBody SmsNotify entity) {
        return smsNotifyService.insert(entity);
    }

    @RequestMapping("/delete")
    public int delete(@RequestParam("id") Long id) {
        return smsNotifyService.delete(id);
    }

    @RequestMapping("/list")
    public List<SmsNotify> getAll() {
        return smsNotifyService.getAll();
    }

    @RequestMapping("/send")
    public boolean sendSms(@RequestParam("phone") String phone) {
        return smsNotifyService.sendSms(phone);
    }
}
