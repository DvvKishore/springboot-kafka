package com.example.kafka_poc.controller;

import com.example.kafka_poc.entity.Orders;
import com.example.kafka_poc.producer.OrderProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderProducer orderProducer;

    @PostMapping
    public String createOrder(@RequestBody Orders order){
        orderProducer.sendOrder(order);
        return "Order sent to Kafka successfully";
    }

}
