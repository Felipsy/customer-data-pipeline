package com.example.kafkaconsumer.service.impl;

import com.example.kafkaconsumer.mongo.domain.MongoCustomer;
import com.example.kafkaconsumer.mongo.repository.MongoCustomerRepository;
import com.example.kafkaconsumer.service.CustomerKafkaConsumerService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class CustomerKafkaConsumerServiceImpl implements CustomerKafkaConsumerService {

    private final MongoCustomerRepository mongoRepository;
    private final ObjectMapper mapper = new ObjectMapper();

    public CustomerKafkaConsumerServiceImpl(MongoCustomerRepository repository) {
        this.mongoRepository = repository;
    }

    @Override
    public void processIncomingMessage(String message) {
        try {
            JsonNode node = mapper.readTree(message);

            MongoCustomer customer = new MongoCustomer();

            if (node.hasNonNull("customerId")) {
                customer.setCustomerId(node.get("customerId").asLong());
            }
            if (node.hasNonNull("firstName")) {
                customer.setFirstName(node.get("firstName").asText());
            }
            if (node.hasNonNull("lastName")) {
                customer.setLastName(node.get("lastName").asText());
            }
            if (node.has("birthDay") && !node.get("birthDay").isNull()) {
                customer.setBirthDay(node.get("birthDay").asInt());
            }
            if (node.has("birthMonth") && !node.get("birthMonth").isNull()) {
                customer.setBirthMonth(node.get("birthMonth").asInt());
            }
            if (node.has("birthYear") && !node.get("birthYear").isNull()) {
                customer.setBirthYear(node.get("birthYear").asInt());
            }
            if (node.hasNonNull("email")) {
                customer.setEmail(node.get("email").asText());
            }

            if (node.has("address") && node.get("address").isObject()) {
                JsonNode addr = node.get("address");
                if (addr.hasNonNull("street"))  customer.setStreet(addr.get("street").asText());
                if (addr.hasNonNull("number"))  customer.setNumber(addr.get("number").asText());
                if (addr.hasNonNull("city"))    customer.setCity(addr.get("city").asText());
                if (addr.hasNonNull("state"))   customer.setState(addr.get("state").asText());
                if (addr.hasNonNull("country")) customer.setCountry(addr.get("country").asText());
            }

            customer.setReceivedAt(Instant.now());

            mongoRepository.save(customer);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<MongoCustomer> getAllCustomers() {
        return mongoRepository.findAll();
    }
}
