package com.example.ProductInventoryManagementSystem.repository;

import com.example.ProductInventoryManagementSystem.models.Frontend;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderPlaceRepo extends MongoRepository<Frontend, String>
{
}
