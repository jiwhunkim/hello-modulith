package com.helloworld

import com.helloworld.config.kafka.KafkaConfig
import com.helloworld.config.mysql.MySqlConfig
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Import

@SpringBootApplication
@Import(
    MySqlConfig::class,
    KafkaConfig::class
)
class SpringAppApiApplication

fun main(args: Array<String>) {
    runApplication<SpringAppApiApplication>(*args)
}
