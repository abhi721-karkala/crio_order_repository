package com.example.order.service;
import com.example.order.dto.request.CreateOrderRequest;
import com.example.order.dto.response.GenericResponse;
import org.springframework.http.ResponseEntity;

public interface OrderService {
    ResponseEntity<GenericResponse> createOrders(CreateOrderRequest createOrderRequest);
    ResponseEntity<GenericResponse> getOrder(Long orderId);
    ResponseEntity<GenericResponse> deleteOrder(Long orderId);
}
