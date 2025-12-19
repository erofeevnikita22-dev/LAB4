package com.example.config;

import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import jakarta.jms.Topic;

@Configuration
@EnableJms
public class JmsConfig
{
    @Bean
    public Topic changesTopic()
    {
        return new ActiveMQTopic("changes.topic");  // Топик для изменений
    }
}