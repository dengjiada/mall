package com.beat.mall.mq;

import com.beat.mall.common.entity.sms.SmsCrond;
import com.beat.mall.module.sms.service.SmsCrondService;
import com.beat.mall.module.sms.service.SmsNotifyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class SmsConsumer {
    @Autowired
    private SmsNotifyService smsNotifyService;

    @Autowired
    private SmsCrondService smsCrondService;

    @RabbitListener(queues = "sms.queue")
    public void sendSms(SmsCrond smsCrond) {
        try {
            boolean success = smsNotifyService.sendSms(smsCrond.getPhone());
            if (success) {
                //发送成功
                smsCrond.setStatus(1);
            } else {
                //发送失败
                smsCrond.setStatus(2);
            }
            //更新任务状态
            smsCrondService.update(smsCrond);
        } catch (Exception e) {
            log.error("执行定时任务发送短信异常，任务ID: {}, 手机号: {}", smsCrond.getId(), smsCrond.getPhone(), e);
            smsCrond.setStatus(2);
            smsCrondService.update(smsCrond);
        }
    }
}
