package com.example.ProductInventoryManagementSystem.controller;
import com.example.ProductInventoryManagementSystem.models.Frontend;
import com.example.ProductInventoryManagementSystem.models.Order;
import com.example.ProductInventoryManagementSystem.models.OrderRequest;
import com.example.ProductInventoryManagementSystem.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    //placing order
    @PostMapping("/add")
    public ResponseEntity<Order> newOrder(@Valid @RequestBody OrderRequest orderRequest)
    {
        Order order = orderService.placeOrder(orderRequest);
        return new ResponseEntity<>(order, HttpStatus.CREATED);
    }
    //refullfillment
    @PutMapping("/{orders-Id}/refullfillment")
    public ResponseEntity<List<Order>> refullfillment(String orderId)
    {
        List<Order> order = Collections.singletonList(orderService.refullfillment(orderId));
        return new ResponseEntity<>(order,HttpStatus.OK);
    }

    //getting all orders
    @GetMapping
    public ResponseEntity<List<Order>> viewAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    //get order by id
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable String id) {
        Order order = orderService.getOrderById(id);
        return new ResponseEntity<>(order, HttpStatus.FOUND);
    }


    //get order by name
    @GetMapping("/fetchByName/{name}")
    public ResponseEntity<List<Order>> fetchByName(@PathVariable String name)
    {
       List<Order> orders= orderService.fetchByCustomer(name);
        return new ResponseEntity<>(orders,HttpStatus.OK);
    }

    // Putting the order / cancel the order
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Map<String, String>> cancelOrder(@PathVariable String id)
    {
        orderService.cancelOrder(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Your order has been cancelled successfully");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    // get customer total spending
    @GetMapping("/customer-Spending")
    public ResponseEntity<Map<String,Double>> getSpendingSummarizeCustomer()
    {
        Map<String,Double> spending = orderService.spendingSummarizeCustomer();
        return new ResponseEntity<>(spending,HttpStatus.OK);
    }

    // orders blw dates
    @GetMapping("/daterange")
    public ResponseEntity<List<Order>> getOrderByDateRange(@RequestParam LocalDateTime startDate,
                                                           @RequestParam LocalDateTime endDate)
    {
        List<Order> orders = orderService.retrieveOrdersByDateRange(startDate, endDate);
        return new ResponseEntity<>(orders,HttpStatus.OK);
    }

    @PostMapping("/add-order")
    public ResponseEntity<?> addOrder(@RequestBody Frontend request) {
        return ResponseEntity.ok(orderService.addOrder(request));
    }

    @GetMapping("/add-order")
    public ResponseEntity<List<Frontend>>  getOrders()
    {
        List<Frontend> frontendList = orderService.getOrderList();
        return new ResponseEntity<>(frontendList,HttpStatus.OK);
    }
}