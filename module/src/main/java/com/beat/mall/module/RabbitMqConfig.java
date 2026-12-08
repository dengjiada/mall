package com.beat.mall.module;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    public static final String SMS_EXCHANGE = "sms.topic";
    public static final String SMS_QUEUE = "sms.queue";
    public static final String SMS_RK = "sms.send";

    @Bean
    public TopicExchange smsTopicExchange() {
        return new TopicExchange(SMS_EXCHANGE, true, false);
    }

    @Bean
    public Queue smsQueue() {
        return new Queue(SMS_QUEUE, true);
    }

    @Bean
    public Binding smsBinding(Queue smsQueue, TopicExchange smsTopicExchange) {
        return BindingBuilder.bind(smsQueue).to(smsTopicExchange).with(SMS_RK);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
