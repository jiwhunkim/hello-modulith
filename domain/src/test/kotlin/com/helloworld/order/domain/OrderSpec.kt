package com.helloworld.order.domain

import io.kotest.core.spec.style.DescribeSpec

class OrderSpec : DescribeSpec() {
    init {
        it(".create") {
            println(Order().id)
            println(Order().id)
            println(Order().id)
        }
    }
}
