package com.example.ProductInventoryManagementSystem.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class ProductDto
{
        private Integer id;
        @NotNull(message = "Name not be Null")
        @NotBlank(message = "Name not blank")
        private String name;
        private String description;
        @Positive
        private Double price;
        @Positive
        private Integer quantity;

        public ProductDto( Integer id,String name, String description, Double price, Integer quantity)
        {
            this.id=id;
            this.name = name;
            this.description = description;
            this.price = price;
            this.quantity = quantity;
        }
}
