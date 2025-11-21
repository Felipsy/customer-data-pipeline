package com.example.kafkaconsumer.controller;

import com.example.kafkaconsumer.mongo.domain.MongoCustomer;
import com.example.kafkaconsumer.service.CustomerKafkaConsumerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerMongoController {

    private final CustomerKafkaConsumerService customerKafkaConsumerService;

    public CustomerMongoController(CustomerKafkaConsumerService customerKafkaConsumerService) {
        this.customerKafkaConsumerService = customerKafkaConsumerService;
    }

    @GetMapping("/mongo")
    public ResponseEntity<List<MongoCustomer>> listFromMongo() {
        List<MongoCustomer> all = customerKafkaConsumerService.getAllCustomers();
        return ResponseEntity.ok(all);
    }
}
