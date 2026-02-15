package com.example.order.controller;

import com.example.order.dto.request.CreateCustomerRequest;
import com.example.order.dto.request.UpdateCustomerRequest;
import com.example.order.dto.response.GenericResponse;
import com.example.order.service.CustomerService;
import org.hibernate.sql.Update;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/create")
    public ResponseEntity<GenericResponse> createCustomer(@Validated @RequestBody CreateCustomerRequest createCustomerRequest) {
        return customerService.createCustomer(createCustomerRequest);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<GenericResponse> getCustomer(@PathVariable Long customerId) {
        return customerService.getCustomer(customerId);
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<GenericResponse> updateCustomer(@PathVariable Long customerId, @RequestBody UpdateCustomerRequest updateCustomerRequest) {
        return customerService.updateCustomer(customerId,updateCustomerRequest);
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<GenericResponse> deleteCustomer(@PathVariable Long customerId) {
        return customerService.deleteCustomer(customerId);
    }
}
