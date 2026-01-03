package com.helloworld.config.mysql

import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration

@Configuration
@ComponentScan(basePackages = ["com.helloworld.config.mysql"])
class MySqlConfig {
}
