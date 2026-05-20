package com.example.ProductInventoryManagementSystem.service;

import com.example.ProductInventoryManagementSystem.models.Frontend;
import com.example.ProductInventoryManagementSystem.enums.OrderStatus;
import com.example.ProductInventoryManagementSystem.exceptions.InsufficientStockException;
import com.example.ProductInventoryManagementSystem.exceptions.InvalidOrderRequestException;
import com.example.ProductInventoryManagementSystem.models.Order;
import com.example.ProductInventoryManagementSystem.models.OrderItem;
import com.example.ProductInventoryManagementSystem.models.OrderRequest;
import com.example.ProductInventoryManagementSystem.models.Product;
import com.example.ProductInventoryManagementSystem.repository.OrderPlaceRepo;
import com.example.ProductInventoryManagementSystem.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private MongoTemplate mongoTemplate;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductService productService;

    @Autowired
    private OrderPlaceRepo orderPlaceRepo ;

    //place order
    public Order placeOrder(OrderRequest orderRequest) {
        List<OrderItem> orderfullfillItems = new ArrayList<>();
        List<OrderItem> orderUnfullfillItems = new ArrayList<>();

        if (orderRequest.getCustomerName() == null || orderRequest.getCustomerName().isBlank()) {
            throw new InvalidOrderRequestException("Customer name cannot null and empty");
        }
        if (orderRequest.getItems().isEmpty()) {
            throw new InvalidOrderRequestException("order must have atleast one item");
        }
        double totalPrice = 0.0;

        for (OrderItem item : orderRequest.getItems())
        {
            Product product = productService.getProductById(String.valueOf(item.getProductId()));
            if (item.getQuantity() == null || item.getQuantity() <= 0) {
                throw new InvalidOrderRequestException("Quality must be greater than 0 for product Id" + item.getProductId());
            }
            if (product.getQuantity() < item.getQuantity())
            {
                throw new InsufficientStockException("Insufficient stock for product" + product.getName() + "Available:" + product.getQuantity() + "Requested:" + item.getQuantity());
            }
            if (product != null)
            {
                if (product.getQuantity() >= item.getQuantity()) {
                    double itemTotalPrice = product.getPrice() * item.getQuantity();
                    OrderItem fullfillItem = new OrderItem(item.getProductId(), item.getQuantity(), itemTotalPrice);
                    orderfullfillItems.add(fullfillItem);
                    totalPrice += itemTotalPrice;
                    productService.reduceStock(String.valueOf(item.getProductId()), item.getQuantity());
                }
                else
                {
                    OrderItem unfullfill = new OrderItem(item.getProductId(), item.getQuantity(), 0.0);
                    orderUnfullfillItems.add(unfullfill);
                }
            }
        }
        Order order = new Order(orderRequest.getCustomerName(), orderfullfillItems, totalPrice);
        order.setStatus(OrderStatus.CONFIRMED);
        orderRepository.save(order);
        return order;
    }

    // refullfillment
    public Order refullfillment(String orderId) {
        Order order = getOrderById(orderId);
        if (order.getOrderUnfullfillItem().isEmpty()) {
            throw new InvalidOrderRequestException("no unfillfilled items");
        }
        List<OrderItem> refullfillment = new ArrayList<>();
        List<OrderItem> newrefullfilled = new ArrayList<>();
        double totalprice = 0.0;
        for (OrderItem item : order.getOrderUnfullfillItem()) {
            Product product = productService.getProductById(String.valueOf(item.getProductId()));
            if (product.getQuantity() >= item.getQuantity()) {
                double itemTotalPrice = product.getPrice() * item.getQuantity();
                OrderItem newfullfilledItem = new OrderItem(item.getProductId(), item.getQuantity(), itemTotalPrice);
                newrefullfilled.add(newfullfilledItem);
                totalprice += itemTotalPrice;
                productService.reduceStock(String.valueOf(item.getProductId()), item.getQuantity());
            } else {
                OrderItem unfullfill = new OrderItem(item.getProductId(), item.getQuantity(), 0.0);
                refullfillment.add(unfullfill);
            }
        }
        order.getOrderfullfillItem().addAll(newrefullfilled);
        order.setOrderUnfullfillItem(refullfillment);
        order.setTotalPrice(order.getTotalPrice()+totalprice);
        orderRepository.save(order);
        return order;
    }


    // get all orders
    public List<Order> getAllOrders()
    {
        return orderRepository.findAll();
    }

    //order by id
    public Order getOrderById(String id)
    {
        return orderRepository.findById(id).orElse(null);
    }

    //fetch order by a customer name
    public List<Order> fetchByCustomer(String name)
    {
        return orderRepository.findByName(name);
    }

    //retrieve orders by data range
    public List<Order> retrieveOrdersByDateRange(LocalDateTime startDate,LocalDateTime endDate)
    {
        return orderRepository.findByOrderDateBetween(startDate,endDate);
    }

    //cancel order

    public void cancelOrder(String orderId)
    {
        Order order = getOrderById(orderId);
          if(order.getStatus()== OrderStatus.SHIPPED || order.getStatus()==OrderStatus.DELIVERED)
            {
                throw new RuntimeException("Order cannot be Cancelled once it is " + order.getStatus());
            }
        for(OrderItem item : order.getOrderfullfillItem())
        {
            productService.restoreStock(String.valueOf((item.getProductId().intValue())),item.getQuantity());
        }
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

    //spendingSummary
    public Map<String,Double> spendingSummarizeCustomer()
    {
        List<Order> orders = orderRepository.findAll();
        if(orders==null)
        {
            return Collections.emptyMap();
        }
        return orders.stream()
                .collect(Collectors.groupingBy(Order::getName,Collectors.summingDouble(Order::getTotalPrice)));
    }


    public Frontend addOrder(Frontend request)
    {
        Frontend entity = new Frontend();
        entity.setProductId(request.getProductId());
        entity.setCustomer(request.getCustomer());
        entity.setPhone(request.getPhone());
        entity.setAddress(request.getAddress());
        entity.setQuantity(request.getQuantity());
       return orderPlaceRepo.save(entity);
    }


    public List<Frontend> getOrderList()
    {
        return orderPlaceRepo.findAll();
    }

}
