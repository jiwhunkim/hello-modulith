package com.helloworld

import com.helloworld.inventory.domain.event.InventoryUpdated
import com.helloworld.order.application.service.OrderService
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import
import org.springframework.modulith.events.core.EventPublicationRegistry
import org.springframework.modulith.events.core.TargetEventPublication
import org.springframework.modulith.test.EnableScenarios
import org.springframework.modulith.test.Scenario

@Import(TestcontainersConfiguration::class)
@SpringBootTest
@EnableScenarios
class ApplicationIntegrationTests {
    @Autowired
    lateinit var orders: OrderService;

    @Autowired
    lateinit var registry: EventPublicationRegistry


    @Test
    fun bootstrapsApplication(scenario: Scenario) {
        scenario.stimulate(Runnable { orders.complete() })
            .andWaitForStateChange(
                { registry.findIncompletePublications() },
                { obj: Collection<TargetEventPublication> -> obj.isEmpty() })
            .andExpect(InventoryUpdated::class.java)
            .toArrive()
    }
}
