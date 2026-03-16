package com.example.kafka_poc.producer;


import com.example.kafka_poc.entity.Orders;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {
    private KafkaTemplate<String, Orders> kafkaTemplate;
    private static final String TOPIC = "order-topic";

    public OrderProducer(KafkaTemplate<String, Orders> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendOrder(Orders order) {

        kafkaTemplate.executeInTransaction(operations -> {
            operations.send(TOPIC, order.getOrderId(), order);
            return true;
        });
        System.out.println("Order sent to Kafka : " + order);
    }
}

