package com.example.order.service;
import com.example.order.dto.request.CreateGroceryRequest;
import com.example.order.dto.request.UpdateGroceryRequest;
import com.example.order.dto.response.GenericResponse;
import org.springframework.http.ResponseEntity;

public interface GroceryService {

    ResponseEntity<GenericResponse> createGrocery(CreateGroceryRequest createGroceryRequest);
    ResponseEntity<GenericResponse> getGrocery(Long groceryId);
    ResponseEntity<GenericResponse> getGroceries();
    ResponseEntity<GenericResponse> updateGrocery(Long groceryId, UpdateGroceryRequest updateGroceryRequest);
    ResponseEntity<GenericResponse> deleteGrocery(Long groceryId);
}
