package com.example.kafka_poc.consumer;

import com.example.kafka_poc.entity.Orders;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class ShippingConsumer {
    @Transactional("kafkaTransactionManager")
    @KafkaListener(topics = "order-topic", groupId = "shipping-group")
    public void processShipping(Orders order){

        System.out.println("Shipping Service Preparing shipment for order : " + order.getOrderId());

    }
}

