package com.example.order.dto.response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GroceryResponse {
    private String name;
    private String category;
    private double price;
    private int quantity;
}
