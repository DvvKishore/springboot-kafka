package com.example.kafka_poc.repository;

import com.example.kafka_poc.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Orders,String> {
}
