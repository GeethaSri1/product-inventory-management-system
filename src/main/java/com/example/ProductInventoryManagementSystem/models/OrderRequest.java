package com.example.ProductInventoryManagementSystem.models;

import lombok.Getter;
import lombok.Setter;

import java.util.*;

@Getter
@Setter
public class OrderRequest {

    private String customerName;
    private List<OrderItem> items;
    public OrderRequest() {}

    public OrderRequest(String customerName, List<OrderItem> items) {
        this.customerName = customerName;
        this.items = items;
    }
}
