package com.example.ProductInventoryManagementSystem.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class OrderItem
{

    private Integer productId;
    private Integer quantity;
    private Double price;

    public OrderItem() {}

    public OrderItem(Integer productId, Integer quantity, Double price) {
        this.productId = productId;
        this.quantity = quantity;
        this.price = price;
    }
}

