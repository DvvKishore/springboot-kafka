package com.example.kafka_poc.consumer;

import com.example.kafka_poc.entity.Orders;
import com.example.kafka_poc.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class OrderConsumer {

    @Autowired
    private OrderRepository repository;

    @Transactional("kafkaTransactionManager")
    @RetryableTopic(attempts = "3",
    backoff = @Backoff(delay = 2000),
    dltTopicSuffix = "-dlt")
    @KafkaListener(topics = "order-topic", groupId = "order-group")
    public void consumeOrder(Orders order)
    {
        System.out.println("Order received from Kafka : " + order);
        if(order.getPrice() < 0){
            throw new RuntimeException("Invalid order price");
        }
        order.setStatus("PROCESSED");
        repository.save(order);
        System.out.println("Order saved to database");
    }
}
