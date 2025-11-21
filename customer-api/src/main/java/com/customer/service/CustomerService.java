package com.customer.service;

import com.customer.dto.CustomerDTO;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    List<CustomerDTO> getCustomers(int page, int size);

    Optional<CustomerDTO> getCustomerAndPublish(long id);
}
