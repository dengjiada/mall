package com.beat.mall.module;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.aliyun.dypnsapi20170525.Client;
import com.aliyun.teaopenapi.models.Config;

@Configuration
public class DypnsConfig {
    @Bean
    public Client dypnsClient() throws Exception {
        Config config = new Config()
                .setCredential(new com.aliyun.credentials.Client())
                .setEndpoint("dypnsapi.aliyuncs.com");
        return new Client(config);
    }
}