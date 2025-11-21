package com.example.kafkaconsumer.mongo.repository;

import com.example.kafkaconsumer.mongo.domain.MongoCustomer;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoCustomerRepository extends MongoRepository<MongoCustomer, String> {
}
