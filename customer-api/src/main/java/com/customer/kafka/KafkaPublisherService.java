package com.customer.kafka;

import com.customer.dto.CustomerDTO;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaPublisherService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper mapper = new ObjectMapper();

    @Value("${app.kafka.topic}")
    private String topic;

    public KafkaPublisherService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishCustomer(CustomerDTO customer) {
        try {
            String payload = mapper.writeValueAsString(customer);
            kafkaTemplate.send(topic, String.valueOf(customer.customerId()), payload);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing customer DTO", e);
        }
    }
}
