package com.example.order.dto.response;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GroceryListResponse {
    private Long id;
    private String name;
    private String category;
    private double price;
}
