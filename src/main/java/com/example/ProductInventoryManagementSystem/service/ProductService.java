package com.example.ProductInventoryManagementSystem.service;

import com.example.ProductInventoryManagementSystem.exceptions.ProductDuplicateException;
import com.example.ProductInventoryManagementSystem.exceptions.ProductNotFoundException;
import com.example.ProductInventoryManagementSystem.models.Product;
import com.example.ProductInventoryManagementSystem.repository.ProductRepository;
import com.mongodb.client.result.UpdateResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import org.springframework.data.mongodb.core.query.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService
{
   @Autowired
    ProductRepository productRepository;
   @Autowired
    MongoTemplate mongoTemplate;

   //add product
    public Product addProduct(Product product)
    {
        for(Product p : productRepository.findAll())
        {
            if(p.getId().equals(product.getId()))
            {
                throw  new ProductDuplicateException("Already these Product exist with id");
            }
        }
        return productRepository.save(product);
    }

    //getAllProducts
    public List<Product> getAllProducts()
    {
        return productRepository.findAll();
    }

    //get product by id
    public Product getProductById(String id)
    {
        for(Product p : productRepository.findAll())
        {
            if(p.getId().equals(id))
            {
                return productRepository.findById(id).orElse(null);
            }
        }
        throw new ProductNotFoundException("Product not found with this id");
    }

    //update product quantity
    public String updateProductQuantity(String name, Integer quantity)
    {
        Query query = new Query();
        query.addCriteria(Criteria.where("name").is(name));
        Update update = new Update();
        update.set("quantity",quantity);
        UpdateResult result = mongoTemplate.updateMulti(query,update,Product.class);
        //return result.getModifiedCount() + "product(s) updated successfully";
        return  "product(s) updated successfully";

    }

    //delete product
    public void deleteById(String id)
    {
        productRepository.deleteById(id);
    }

    //filterByPrice
    public List<Product> filterByPrice(Double min,Double max)
    {
        return productRepository.filterByPrice(min,max);
    }

    public void restoreStock(String productId, Integer quantity)
    {
        Product product = getProductById(productId);
        product.setQuantity(product.getQuantity() + quantity);
        productRepository.save(product);
    }


    public void reduceStock(String productId, int quantity)
    {
        Product product = getProductById(productId);
        int newQuantity= product.getQuantity() - quantity;
        product.setQuantity(newQuantity);
        productRepository.save(product);
    }


//    public List<Product> getLowStockProducts(int thershold)
//    {
//        Query query = new Query();
//        query.addCriteria(Criteria.where("quantity").lt(thershold));
//        return mongoTemplate.find(query,Product.class);
//    }

   public List<Product> getLowStockProducts(int thershold)
   {
       return productRepository.findAll()
               .stream()
               .filter(n->n.getQuantity()<thershold)
               .collect(Collectors.toList());
   }

    public double getTotalInventoryValue()
    {
        return productRepository.findAll().stream()
                .mapToDouble(n->n.getPrice()*n.getQuantity())
                .sum();
    }
}
