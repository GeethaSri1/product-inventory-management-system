package com.example.ProductInventoryManagementSystem.models;

import com.example.ProductInventoryManagementSystem.enums.OrderStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.lang.annotation.Documented;
import java.time.LocalDateTime;
import java.util.List;
@Getter
@Setter
@Document(collection = "Order")
public class Order
{
    @Id
    private String id;

    @NotBlank(message = "Customer Name cannot be blank")
    @NotNull(message = "Customer Name cannot be Null")
    private String name;
    List<OrderItem> orderfullfillItem;
    List<OrderItem> orderUnfullfillItem;
    private Double totalPrice;
    private LocalDateTime orderDate;
    private OrderStatus status;

    public Order() {}

    public Order(String name, List<OrderItem> orderfullfillItem, Double totalPrice)
    {
        this.name=name;
        this.orderfullfillItem=orderfullfillItem;
        this.totalPrice=totalPrice;
        this.orderDate=LocalDateTime.now();
        this.status=OrderStatus.PENDING;
    }

}
