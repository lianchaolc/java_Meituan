package com.meituan.demo.config;
import org.springframework.amqp.core.*;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration

@ConditionalOnProperty(prefix = "rabbit", name = "enable", havingValue = "true")
public class RabbitConfig {
    public static final String QUEUE_NAME = "user_add_queue";

    @Bean
    public Queue userQueue() {
        return new Queue(QUEUE_NAME, true); // 持久化队列
    }
}
