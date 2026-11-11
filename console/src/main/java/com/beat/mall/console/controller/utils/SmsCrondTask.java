package com.beat.mall.console.controller.utils;

import com.beat.mall.module.sms.entity.SmsCrond;
import com.beat.mall.module.sms.service.SmsCrondService;
import com.beat.mall.module.sms.service.SmsNotifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SmsCrondTask {
    @Autowired
    private SmsCrondService smsCrondService;

    @Autowired
    private SmsNotifyService smsNotifyService;

    //扫描任务表改成每天10点扫，不然太频繁了，日志会很大
    @Scheduled(cron = "0 0 10 * * *")
    public void sendSms() {
        //扫描任务表 拿到status = 0
        SmsCrond smsCrond = smsCrondService.getByStatus(0);

        //发短信
        if (smsCrond != null) {
            try {
                boolean success = smsNotifyService.sendSms(smsCrond.getPhone());

                if (success) {
                    //更新任务表的status 为 1 -- 发送成功
                    smsCrond.setStatus(1);
                } else {
                    //更新任务表的status 为 2 -- 发送失败
                    smsCrond.setStatus(2);
                }
                smsCrondService.update(smsCrond);
            } catch (Exception e) {
                log.error("执行定时任务发送短信异常，任务ID: {}, 手机号: {}", smsCrond.getId(), smsCrond.getPhone(), e);
                smsCrond.setStatus(2);
                smsCrondService.update(smsCrond);
            }
        }
    }
}
