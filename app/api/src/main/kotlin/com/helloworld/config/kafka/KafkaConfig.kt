package com.helloworld.config.kafka

import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration

@Configuration
@ComponentScan(basePackages = ["com.helloworld.order"], lazyInit = true)
class KafkaConfig {
}
