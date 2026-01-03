package com.helloworld.order.domain

import org.springframework.modulith.events.Externalized

@Externalized("order-event::#{#this.getId()}")
data class OrderMessage(val id: Long)
