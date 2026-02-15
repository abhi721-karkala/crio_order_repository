package com.example.order.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateGroceryRequest {

    @NotBlank(message = "Name must not be empty")
    private String name;

    @NotBlank(message = "Category must not be empty")
    private String category;

    @NotNull(message = "Price must not be null")
    @Positive(message = "Price must be greater than 0")
    private double price;

    @NotNull(message = "Quantity must not be null")
    @Positive(message = "Quantity must be greater than 0")
    private int quantity;
}
