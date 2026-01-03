package com.helloworld.inventory.application.service

import com.helloworld.inventory.domain.event.InventoryUpdated
import com.helloworld.order.domain.event.OrderCompleted
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.context.ApplicationEventPublisher
import org.springframework.modulith.events.ApplicationModuleListener
import org.springframework.stereotype.Service

@Service
class InventoryService(private val publisher: ApplicationEventPublisher) {
    val log = KotlinLogging.logger {}

    @ApplicationModuleListener
    fun on(orderCompleted: OrderCompleted) {
        log.info { this.javaClass.name }
        publisher.publishEvent(InventoryUpdated(1L))
    }
}
