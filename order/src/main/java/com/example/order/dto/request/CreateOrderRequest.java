package com.example.order.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CreateOrderRequest {

    @NotNull(message = "customerId must not be null")
    @Positive(message = "customerId must be greater than 0")
    private Long customerId;

    @NotNull(message = "orders must not be null")
    private List<ItemOrderRequest> itemOrderRequests;
}
