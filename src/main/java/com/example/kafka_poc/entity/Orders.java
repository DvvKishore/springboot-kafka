package com.example.kafka_poc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Orders {

    @Id
    private String orderId;

    private String product;

    private double price;

    private String status;

}
