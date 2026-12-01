package com.backend.meety.global.config;

import org.springframework.boot.amqp.autoconfigure.RabbitTemplateCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public RabbitTemplateCustomizer publisherConnectionCustomizer() {
        return template -> template.setUsePublisherConnection(true);
    }
}
