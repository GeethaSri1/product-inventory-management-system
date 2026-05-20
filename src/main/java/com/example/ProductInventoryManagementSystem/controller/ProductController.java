package com.example.ProductInventoryManagementSystem.controller;

import com.example.ProductInventoryManagementSystem.models.Product;
import com.example.ProductInventoryManagementSystem.service.ProductService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "*")
public class ProductController
{
    @Autowired
    ProductService productService;

    @PostMapping
    public ResponseEntity<Map<String,String>> addProduct(@Valid @RequestBody Product product)
    {
        productService.addProduct(product);
        Map<String,String> addedProduct= new HashMap<>();
        addedProduct.put("message","Product added successfully");
        return ResponseEntity.status(HttpStatus.CREATED).body(addedProduct);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts()
    {
        List<Product> s = productService.getAllProducts();
        return ResponseEntity.status(HttpStatus.OK).body(s);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        Product s = productService.getProductById(id);
        return ResponseEntity.status(HttpStatus.OK).body(s);
    }

    @PatchMapping("/{name}/{quantity}")
    public ResponseEntity<Map<String,String>> updateProductQuantity( @PathVariable String name, @PathVariable Integer quantity)
    {
        String resultMessage = productService.updateProductQuantity(name, quantity);
        Map<String,String> updatingProduct = new HashMap<>();
        updatingProduct.put("message",resultMessage);
        return ResponseEntity.status(HttpStatus.CREATED).body(updatingProduct);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> deleteProductQuantity(@PathVariable String id)
    {
        productService.deleteById(id);
        Map<String,String> deletingProduct = new HashMap<>();
        deletingProduct.put("message","Product deleted  successfully");
        return ResponseEntity.status(HttpStatus.OK).body(deletingProduct);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterByPrice(@PathVariable (required = false)Double min, @PathVariable (required = false)Double max)
    {
        List<Product> s1 = productService.filterByPrice(min, max);
        return ResponseEntity.status(HttpStatus.OK).body(s1);
    }

    @GetMapping("/getproductsBythershold/{threshold}")
    public List<Product> getLowStockProducts(@PathVariable int threshold)
    {
        return productService.getLowStockProducts(threshold);
    }

    @GetMapping("/getTotalInventory")
    public double getTotalInventoryValue()
    {
        return productService.getTotalInventoryValue();
    }



}
