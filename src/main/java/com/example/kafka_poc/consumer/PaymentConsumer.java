package com.example.kafka_poc.consumer;

import com.example.kafka_poc.entity.Orders;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class PaymentConsumer {
    @Transactional("kafkaTransactionManager")
    @KafkaListener(topics = "order-topic", groupId ="payment-group")
    public void processPayment(Orders order)
    {
        System.out.println("Payment Service Processing Order : " + order.getOrderId());
    }
}
