package com.example.kafkaconsumer.service;

import com.example.kafkaconsumer.mongo.domain.MongoCustomer;

import java.util.List;

public interface CustomerKafkaConsumerService {

    /**
     * Procesa un mensaje crudo de Kafka (JSON) y lo guarda en MongoDB.
     */
    void processIncomingMessage(String message);

    /**
     * Obtiene todos los clientes almacenados en MongoDB.
     */
    List<MongoCustomer> getAllCustomers();
}
