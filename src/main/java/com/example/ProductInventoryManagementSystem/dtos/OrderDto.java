package com.example.ProductInventoryManagementSystem.dtos;

import com.example.ProductInventoryManagementSystem.models.OrderItem;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class OrderDto
{
    private Integer id;

    @NotBlank(message = "Customer Name cannot be blank")
    @NotNull(message = "Customer Name cannot be Null")
    private String name;

    List<OrderItem> orderItem;
    private Double totalPrice;
    private  LocalDateTime orderDate;

    public OrderDto(){

    }

    public OrderDto(Integer id,String name, List<OrderItem> orderItems, Double totalPrice)
    {
        this.id=id;
        this.name=name;
        this.orderItem=orderItems;
        this.totalPrice=totalPrice;
        this.orderDate=java.time.LocalDateTime.now();
    }
}
