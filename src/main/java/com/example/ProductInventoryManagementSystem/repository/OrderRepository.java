package com.example.ProductInventoryManagementSystem.repository;

import com.example.ProductInventoryManagementSystem.models.Order;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Repository
public interface OrderRepository extends MongoRepository<Order,String>
{
    @Query("{'name':?0}")
    List<Order> findByName(String name);

    List<Order> findByOrderDateBetween(LocalDateTime startDate, LocalDateTime enddate);
//
//    1. Find orders by customer name
//    @Query("{ 'customerName': ?0 }")
//    List<Order> findByCustomerName(String customerName);
//    Purpose: View all orders for a customer.

//   2. Find orders by status
//    @Query("{ 'status': ?0 }")
//    List<Order> findByStatus(String status);
//    Purpose: Helps admins track orders by their lifecycle (e.g., CONFIRMED, SHIPPED, CANCELLED).

//   3. Find orders within a date range
//
//    @Query("{ 'orderDate': { $gte: ?0, $lte: ?1 } }")
//    List<Order> findOrdersBetween(Date startDate, Date endDate);
//    Purpose: For reports and analytics (e.g., monthly sales summary).

//    4. Find orders containing a specific product
//
//    @Query("{ 'orderItems.productId': ?0 }")
//    List<Order> findByProductId(String productId);
//    Purpose: To track which orders included a given product.

//    5. Find cancelled orders
//
//    @Query("{ 'status': 'CANCELLED' }")
//    List<Order> findCancelledOrders();
//    Purpose: To calculate refund amounts or analyze cancellation trends.

//     6. Find total sales for a date (aggregation)
//
//    @Aggregation(pipeline = {
//            "{ $match: { 'status': 'DELIVERED' } }",
//            "{ $group: { _id: null, totalSales: { $sum: '$totalPrice' } } }"
//    })
//    List<Map<String, Object>> calculateTotalSales();
}
