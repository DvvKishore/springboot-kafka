package com.example.kafka_poc.consumer;

import com.example.kafka_poc.entity.Orders;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class InventoryConsumer {
    @Transactional("kafkaTransactionManager")
    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void processInventory(Orders order)
    {
        System.out.println("Inventory Service Updating stock for : " + order.getProduct());
    }
}
