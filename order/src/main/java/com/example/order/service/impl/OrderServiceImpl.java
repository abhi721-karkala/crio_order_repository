package com.example.order.service.impl;

import com.example.order.dto.request.CreateOrderRequest;
import com.example.order.dto.request.ItemOrderRequest;
import com.example.order.dto.response.GenericResponse;
import com.example.order.entitity.Customer;
import com.example.order.entitity.Grocery;
import com.example.order.entitity.OrderData;
import com.example.order.repository.CustomerRepository;
import com.example.order.repository.GroceryRepository;
import com.example.order.repository.OrderDataRepository;
import com.example.order.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    private final CustomerRepository customerRepository;

    private final GroceryRepository groceryRepository;

    private final OrderDataRepository orderDataRepository;

    public OrderServiceImpl(CustomerRepository customerRepository, GroceryRepository groceryRepository, OrderDataRepository orderDataRepository) {
        this.customerRepository = customerRepository;
        this.groceryRepository = groceryRepository;
        this.orderDataRepository = orderDataRepository;
    }


    @Override
    public ResponseEntity<GenericResponse> createOrders(CreateOrderRequest createOrderRequest) {

        Optional<Customer> customerOpt =
                customerRepository.findById(createOrderRequest.getCustomerId());

        if (customerOpt.isEmpty()) {
            return new ResponseEntity<>(
                    new GenericResponse(HttpStatus.NOT_FOUND.value(),
                            "Customer not found", null),
                    HttpStatus.NOT_FOUND
            );
        }

        try {
            OrderData orderData = arrangeItemData(createOrderRequest, customerOpt.get());

            return new ResponseEntity<>(
                    new GenericResponse(HttpStatus.CREATED.value(),
                            "Order created successfully!!", orderData),
                    HttpStatus.CREATED
            );

        } catch (RuntimeException e) {
            return new ResponseEntity<>(
                    new GenericResponse(HttpStatus.BAD_REQUEST.value(),
                            e.getMessage(), null),
                    HttpStatus.BAD_REQUEST
            );
        }
    }

    @Override
    public ResponseEntity<GenericResponse> getOrder(Long orderId) {
        Optional<OrderData> orderOpt = orderDataRepository.findById(orderId);

        if (orderOpt.isEmpty()) {
            return new ResponseEntity<>(
                    new GenericResponse(HttpStatus.NOT_FOUND.value(),
                            "Order not found", null),
                    HttpStatus.NOT_FOUND
            );
        }

        return new ResponseEntity<>(
                new GenericResponse(HttpStatus.OK.value(),
                        "Order fetched successfully",
                        orderOpt.get()),
                HttpStatus.OK
        );
    }

    @Override
    @Transactional
    public ResponseEntity<GenericResponse> deleteOrder(Long orderId) {

        OrderData order = orderDataRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        for (Grocery orderGrocery : order.getGroceries()) {

            Grocery inventoryGrocery = groceryRepository.findById(orderGrocery.getId())
                    .orElseThrow(() ->
                            new RuntimeException("Grocery not found"));

            inventoryGrocery.setQuantity(
                    inventoryGrocery.getQuantity() + orderGrocery.getQuantity());

            groceryRepository.save(inventoryGrocery);
        }

        orderDataRepository.delete(order);

        return new ResponseEntity<>(
                new GenericResponse(HttpStatus.OK.value(),
                        "Order deleted successfully", null),
                HttpStatus.OK
        );
    }

    @Transactional
    public OrderData arrangeItemData(CreateOrderRequest createOrderRequest,
                                     Customer customer) {

        if (createOrderRequest.getItemOrderRequests().isEmpty()) {
            throw new RuntimeException("Order items cannot be empty");
        }

        OrderData orderData = new OrderData();
        List<Grocery> groceryData = new ArrayList<>();

        double totalAmt = 0;

        for (ItemOrderRequest itemOrderRequest : createOrderRequest.getItemOrderRequests()) {

            Grocery inventoryGrocery = groceryRepository
                    .findById(itemOrderRequest.getItemId())
                    .orElseThrow(() ->
                            new RuntimeException("Grocery not found with ID: "
                                    + itemOrderRequest.getItemId()));

            int orderedQty = itemOrderRequest.getQuantity();

            totalAmt += inventoryGrocery.getPrice() * orderedQty;

            if (orderedQty <= 0) {
                throw new RuntimeException("Quantity must be greater than zero");
            }

            if (orderedQty > inventoryGrocery.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for grocery: " + inventoryGrocery.getName());
            }

            inventoryGrocery.setQuantity(
                    inventoryGrocery.getQuantity() - orderedQty);
            groceryRepository.save(inventoryGrocery);

            Grocery orderGrocery = new Grocery();
            orderGrocery.setId(inventoryGrocery.getId());
            orderGrocery.setName(inventoryGrocery.getName());
            orderGrocery.setQuantity(orderedQty);
            orderGrocery.setPrice(inventoryGrocery.getPrice());
            groceryData.add(orderGrocery);
        }

        orderData.setCustomer(customer);
        orderData.setGroceries(groceryData);
        orderData.setTotalAmt(totalAmt);

        return orderDataRepository.save(orderData);
    }
}
