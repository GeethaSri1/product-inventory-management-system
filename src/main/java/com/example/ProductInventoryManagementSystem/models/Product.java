package com.example.ProductInventoryManagementSystem.models;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Product")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Product
{
    @Id
    private String id;

    @NotNull(message = "Name not be Null")
    @NotBlank(message = "Name not blank")
    private String name;
    private String description;
    @Positive
    private Double price;
    @Positive
    private Integer quantity;

    public Product(String name, String description, Double price, Integer quantity)
    {
        this.name = name;
        this.description = description;
        this.price = price;
        this.quantity = quantity;
    }
}
