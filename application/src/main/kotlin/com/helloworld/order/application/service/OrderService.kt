package com.helloworld.order.application.service

import com.helloworld.order.domain.event.OrderCompleted

import org.springframework.context.ApplicationEventPublisher
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class OrderService(
    private val publisher: ApplicationEventPublisher
) {
    @Transactional
    fun complete() {
        publisher.publishEvent(OrderCompleted(1))
    }
}
