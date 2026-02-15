package com.example.order.dto.response;

import com.example.order.entitity.OrderData;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CustomerResponse {
    private String name;
    private String email;
    private String address;
    private String phone;
    private List<OrderData> orders;
}
