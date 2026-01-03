package com.helloworld.order.domain.event

import org.jmolecules.event.types.DomainEvent

data class OrderCompleted(val id: Long): DomainEvent

