package com.helloworld.order.adapter.inside.web

import com.helloworld.order.domain.OrderMessage
import com.helloworld.order.application.service.OrderService
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.context.ApplicationEventPublisher
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class OrderController(private val orderService: OrderService,
                      private val publisher: ApplicationEventPublisher) {
    val log = KotlinLogging.logger {}

    @GetMapping("/order/completed")
    @Transactional
    fun completed() {
        publisher.publishEvent(OrderMessage(1L))
        orderService.complete()
    }
}
