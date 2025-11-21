package com.example.kafkaconsumer.kafka;

import com.example.kafkaconsumer.service.CustomerKafkaConsumerService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private final CustomerKafkaConsumerService customerService;

    public KafkaConsumerService(CustomerKafkaConsumerService customerService) {
        this.customerService = customerService;
    }

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void listen(String message) {
        customerService.processIncomingMessage(message);
    }
}
