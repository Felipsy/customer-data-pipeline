package com.customer.controller;

import com.customer.dto.CustomerDTO;
import com.customer.kafka.KafkaPublisherService;
import com.customer.service.CustomerService;
import com.customer.snowflake.SnowflakeRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @Operation(
            summary = "Get customers from Snowflake (paginated)",
            description = "Retrieves customers from SNOWFLAKE_SAMPLE_DATA.TPCDS_SF100TCL.CUSTOMER with current address joined from CUSTOMER_ADDRESS."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Customers retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CustomerDTO.class))),
            @ApiResponse(responseCode = "500", description = "Snowflake query error",
                    content = @Content(mediaType = "text/plain"))
    })
    @GetMapping
    public ResponseEntity<?> getAll(@RequestParam(defaultValue = "1") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        try {
            List<CustomerDTO> customers = customerService.getCustomers(page, size);
            Map<String, Object> response = new HashMap<>();
            response.put("page", page);
            response.put("size", size);
            response.put("count", customers.size());
            response.put("data", customers);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error retrieving customers: " + e.getMessage());
        }
    }

    @Operation(
            summary = "Fetch a customer by ID and publish to Kafka",
            description = "Fetches a single customer by C_CUSTOMER_SK from Snowflake and publishes it to Kafka topic customer-topic."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Customer fetched and published",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = CustomerDTO.class))),
            @ApiResponse(responseCode = "404", description = "Customer not found",
                    content = @Content(mediaType = "text/plain")),
            @ApiResponse(responseCode = "500", description = "Snowflake/Kafka error",
                    content = @Content(mediaType = "text/plain"))
    })
    @GetMapping("/fetch/{id}")
    public ResponseEntity<?> getById(@PathVariable long id) {
        try {
            Optional<CustomerDTO> opt = customerService.getCustomerAndPublish(id);
            if (opt.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            CustomerDTO dto = opt.get();
            return ResponseEntity.ok(Map.of("sentCustomerId", dto.customerId()));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error processing customer: " + e.getMessage());
        }
    }
}
