package com.beat.mall.module.sms.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@ConditionalOnProperty(name = "sms.enabled", havingValue = "true")
public class SmsAsyncService {
    @Autowired
    private SmsNotifyService service;

    @Autowired
    @Qualifier("smsAsyncExecutor")
    private ThreadPoolTaskExecutor executor;

    public void sendSms(String phones) {
        String[] split = phones.split("\\$");

        for (String phone : split) {
            executor.submit(() -> {
                try {
                    service.sendSms(phone);
                } catch (Exception e) {
                    log.error("发短信异常：{}", phone);
                }
            });
        }
    }
}
