package com.beat.mall.console;

import com.aliyun.dypnsapi20170525.Client;
import com.aliyun.teaopenapi.models.Config;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "sms.enabled", havingValue = "true")
public class DypnsConfig {
    @Bean
    public Client dypnsClient() throws Exception {
        Config config = new Config()
                .setCredential(new com.aliyun.credentials.Client())
                .setEndpoint("dypnsapi.aliyuncs.com");
        return new Client(config);
    }
}