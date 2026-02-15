package com.example.order.controller;
import com.example.order.dto.request.CreateOrderRequest;
import com.example.order.dto.response.GenericResponse;
import com.example.order.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }


    @PostMapping("/create")
    public ResponseEntity<GenericResponse> createOrder(@Validated @RequestBody CreateOrderRequest createCustomerRequest) {
        return orderService.createOrders(createCustomerRequest);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<GenericResponse> getOrderById(
            @PathVariable Long orderId) {
        return orderService.getOrder(orderId);
    }

    @DeleteMapping("/{orderId}")
    public ResponseEntity<GenericResponse> deleteOrderById(
            @PathVariable Long orderId) {
        return orderService.deleteOrder(orderId);
    }
}
