package com.example.ProductInventoryManagementSystem.enums;

import lombok.Getter;
import lombok.Setter;

@Getter
public enum OrderStatus
{
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED;

    OrderStatus() {}
}
