package com.example.order.controller;

import com.example.order.dto.request.CreateCustomerRequest;
import com.example.order.dto.request.CreateGroceryRequest;
import com.example.order.dto.request.UpdateCustomerRequest;
import com.example.order.dto.request.UpdateGroceryRequest;
import com.example.order.dto.response.GenericResponse;
import com.example.order.service.GroceryService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/groceries")
public class GroceryController {

    private final GroceryService groceryService;

    public GroceryController(GroceryService groceryService) {
        this.groceryService = groceryService;
    }

    @PostMapping("/create")
    public ResponseEntity<GenericResponse> createGrocery(@Validated @RequestBody CreateGroceryRequest createGroceryRequest) {
        return groceryService.createGrocery(createGroceryRequest);
    }

    @GetMapping("/{groceryId}")
    public ResponseEntity<GenericResponse> getGrocery(@PathVariable Long groceryId) {
        return groceryService.getGrocery(groceryId);
    }

    @GetMapping("/items")
    public ResponseEntity<GenericResponse> getGroceries() {
        return groceryService.getGroceries();
    }

    @PutMapping("/{groceryId}")
    public ResponseEntity<GenericResponse> updateGrocery(@PathVariable Long groceryId, @RequestBody UpdateGroceryRequest updateGroceryRequest) {
        return groceryService.updateGrocery(groceryId,updateGroceryRequest);
    }

    @DeleteMapping("/{groceryId}")
    public ResponseEntity<GenericResponse> deleteGrocery(@PathVariable Long groceryId) {
        return groceryService.deleteGrocery(groceryId);
    }
}
