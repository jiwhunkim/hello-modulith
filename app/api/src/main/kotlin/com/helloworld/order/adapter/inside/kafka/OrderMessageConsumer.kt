package com.helloworld.order.adapter.inside.kafka

import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.stereotype.Service


@Service
class OrderMessageConsumer {
    val log = KotlinLogging.logger {}

//    @KafkaListener(id = "orderEventListener", topics = ["order-event"])
//    fun on(
//        @Header(KafkaHeaders.RECEIVED_TOPIC) topic: String,
//        @Header(KafkaHeaders.RECEIVED_PARTITION) partition: String,
//        @Header(KafkaHeaders.RECEIVED_KEY) key: String,
//        message: OrderMessage
//    ) {
//        log.info { "[ORDER][KAFKA][CONSUMER][$topic][$partition][$key][$message]" }
//    }

}
