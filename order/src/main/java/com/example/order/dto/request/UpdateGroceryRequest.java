package com.example.order.dto.request;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UpdateGroceryRequest {
    private String name;
    private String category;
    private double price;
    private int quantity;
}
