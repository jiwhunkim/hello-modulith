package com.helloworld.order.domain;

import org.jmolecules.ddd.types.AggregateRoot;
import org.jmolecules.ddd.types.Identifier;

import java.util.UUID;

public class Order implements AggregateRoot<Order, Order.OrderId> {
    private final OrderId id;

    public Order() {
        this.id = new OrderId(UUID.randomUUID());
    }

    @Override
    public OrderId getId() {
        return id;
    }

    public record OrderId(UUID orderId) implements Identifier {

    }
}
