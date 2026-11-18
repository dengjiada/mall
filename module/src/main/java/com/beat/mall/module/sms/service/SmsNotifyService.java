package com.beat.mall.module.sms.service;

import com.aliyun.dypnsapi20170525.Client;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeRequest;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeResponse;
import com.aliyun.dypnsapi20170525.models.SendSmsVerifyCodeResponseBody;
import com.beat.mall.annotations.DS;
import com.beat.mall.module.sms.entity.SmsNotify;
import com.beat.mall.module.sms.mapper.SmsNotifyMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@ConditionalOnProperty(name = "sms.enabled", havingValue = "true")
public class SmsNotifyService {

    @Resource
    private SmsNotifyMapper mapper;

    @Autowired
    private Client dypnsClient;

    private static final String SIGN_NAME = "恒创联众";
    private static final String TEMPLATE_CODE = "100001";

    @DS("slave")
    public SmsNotify getById(Long id) {
        SmsNotify entity = mapper.getById(id);
        if (entity == null) {
            throw new RuntimeException("SmsNotify不存在: " + id);
        }
        return entity;
    }

    @DS("slave")
    public SmsNotify extractById(Long id) {
        return mapper.extractById(id);
    }

    public Long update(SmsNotify entity) {
        int time = (int) (System.currentTimeMillis() / 1000);
        entity.setUpdateTime(time);
        mapper.update(entity);
        return entity.getId();
    }

    public Long insert(SmsNotify entity) {
        int time = (int) (System.currentTimeMillis() / 1000);
        entity.setCreateTime(time);
        entity.setUpdateTime(time);
        mapper.insert(entity);
        return entity.getId();
    }

    public int delete(Long id) {
        int time = (int) (System.currentTimeMillis() / 1000);
        return mapper.delete(id, time);
    }

    @DS("slave")
    public List<SmsNotify> getAll() {
        return mapper.getAll();
    }

    public boolean sendSms(String phone) {
        //构造请求
        SendSmsVerifyCodeRequest request = new SendSmsVerifyCodeRequest()
                .setPhoneNumber(phone)
                .setSignName(SIGN_NAME)
                .setTemplateCode(TEMPLATE_CODE)
                .setTemplateParam("{\"code\":\"##code##\",\"min\":\"5\"}");

        String resultLog;
        String requestId = null;
        boolean success = false;

        try {
            SendSmsVerifyCodeResponse response = dypnsClient.sendSmsVerifyCode(request);
            SendSmsVerifyCodeResponseBody body = response.getBody();

            // 注意：融合认证接口的成功判断标准可能是 "OK" 或 "0"，请以实际返回为准
            if ("OK".equals(body.getCode()) || "0".equals(body.getCode())) {
                success = true;
                requestId = body.getRequestId();
                resultLog = "发送成功";
                log.info("短信发送成功，Phone: {}, BizId: {}", phone, requestId);
            } else {
                resultLog = "发送失败，错误码: " + body.getCode() + ", 信息: " + body.getMessage();
                log.error("短信发送失败: {}", resultLog);
            }
        } catch (Exception e) {
            resultLog = "发送异常: " + e.getMessage();
            log.error("短信发送发生异常", e);
        }

        // 无论成功失败，都保存记录到数据库
        int timeStamp = (int) (System.currentTimeMillis() / 1000);
        SmsNotify smsNotify = new SmsNotify().setPhone(phone)
                .setContent("模板:" + TEMPLATE_CODE + ", 参数: ##code##")
                .setResult(resultLog)
                .setBizId(requestId)
                .setCreateTime(timeStamp)
                .setUpdateTime(timeStamp)
                .setIsDeleted(0);

        mapper.insert(smsNotify);

        return success;
    }
}