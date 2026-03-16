package com.example.kafka_poc.consumer;

import com.example.kafka_poc.entity.Orders;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class DltConsumer {
    @KafkaListener(topics = "order-topic-dlt")
    public void consumeDlt(Orders order)
    {
        System.out.println("Message moved to DLT : " + order);
    }
}
