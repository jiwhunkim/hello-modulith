package com.helloworld.inventory.domain.event

import org.jmolecules.event.types.DomainEvent

data class InventoryUpdated(val id: Long): DomainEvent
