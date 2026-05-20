package com.example.ProductInventoryManagementSystem.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "orderPlaced_collection")
public class Frontend {

    @Id
    private String _id;

    private String productId ;
    private String customer ;
    private String phone;
    private String address ;
    private long quantity;
}
