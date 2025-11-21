package com.customer.service.impl;

import com.customer.dto.CustomerDTO;
import com.customer.kafka.KafkaPublisherService;
import com.customer.service.CustomerService;
import com.customer.snowflake.SnowflakeRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;
@Service
public class CustomerServiceImpl implements CustomerService {

    private final SnowflakeRepository snowflakeRepository;
    private final KafkaPublisherService kafkaPublisherService;

    public CustomerServiceImpl(SnowflakeRepository snowflakeRepository, KafkaPublisherService kafkaPublisherService) {
        this.snowflakeRepository = snowflakeRepository;
        this.kafkaPublisherService = kafkaPublisherService;
    }

    /**
     * Obtiene clientes de Snowflake de forma paginada.
     */
    @Override
    public List<CustomerDTO> getCustomers(int page, int size) {
        try {
            return snowflakeRepository.getCustomers(page, size);
        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving customers from Snowflake", e);
        }
    }

    /**
     * Obtiene un cliente por ID desde Snowflake y lo publica en Kafka.
     * Retorna el DTO para que el controller pueda responder al cliente HTTP.
     */
    @Override
    public Optional<CustomerDTO> getCustomerAndPublish(long id) {
        try {
            Optional<CustomerDTO> opt = snowflakeRepository.getCustomerById(id);

            opt.ifPresent(kafkaPublisherService::publishCustomer);

            return opt;

        } catch (SQLException e) {
            throw new RuntimeException("Error retrieving customer by ID from Snowflake", e);
        }
    }
}
