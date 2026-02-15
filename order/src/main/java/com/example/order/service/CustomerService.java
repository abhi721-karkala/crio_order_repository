package com.example.order.service;

import com.example.order.dto.request.CreateCustomerRequest;
import com.example.order.dto.request.UpdateCustomerRequest;
import com.example.order.dto.response.GenericResponse;
import org.springframework.http.ResponseEntity;

public interface CustomerService {

    ResponseEntity<GenericResponse> createCustomer(CreateCustomerRequest createCustomerRequest);
    ResponseEntity<GenericResponse> getCustomer(Long customerId);
    ResponseEntity<GenericResponse> updateCustomer(Long customerId, UpdateCustomerRequest updateCustomerRequest);
    ResponseEntity<GenericResponse> deleteCustomer(Long customerId);
}
