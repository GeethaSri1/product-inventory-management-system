package com.example.ProductInventoryManagementSystem.repository;

import com.example.ProductInventoryManagementSystem.models.Product;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ProductRepository extends MongoRepository<Product,String>
{
    @Query(value = "{ 'price': { $gte: ?0, $lte: ?1 } }")
    public List<Product> filterByPrice(Double min, Double max);
}
// 1. Find by name
//@Query("{ 'name': ?0 }")
//List<Product> findByName(String name);
//Purpose: Get all products with a given name.

// 2. Find by category
//@Query("{ 'category': ?0 }")
//List<Product> findByCategory(String category);
//Purpose: Useful for filtering products by category.

// 3. Find products within a price range
//@Query("{ 'price': { $gte: ?0, $lte: ?1 } }")
//List<Product> findByPriceRange(Double minPrice, Double maxPrice);
//Purpose: For filters like “show products between ₹1000 and ₹5000”.


//4. Find all products with low stock
//@Query("{ 'quantity': { $lt: ?0 } }")
//List<Product> findLowStockProducts(int threshold);
//Purpose: Helps in inventory management and alerts.

//5. Search by name (case-insensitive)
//@Query("{ 'name': { $regex: ?0, $options: 'i' } }")
//List<Product> searchByName(String keyword);
//Purpose: For implementing search bar functionality.

//6. Find all available products
//@Query("{ 'quantity': { $gt: 0 } }")
//List<Product> findAllAvailable();