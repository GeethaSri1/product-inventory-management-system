package com.example.ProductInventoryManagementSystem.service;

import com.example.ProductInventoryManagementSystem.exceptions.ProductDuplicateException;
import com.example.ProductInventoryManagementSystem.exceptions.ProductNotFoundException;
import com.example.ProductInventoryManagementSystem.models.Product;
import com.example.ProductInventoryManagementSystem.repository.ProductRepository;
import com.mongodb.client.result.UpdateResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private MongoTemplate mongoTemplate;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setup() {
        product = new Product();
        product.setId("P101");
        product.setName("Laptop");
        product.setPrice(50000.0);
        product.setQuantity(10);
    }

    // ---------- ADD PRODUCT ----------

    @Test
    void addProduct_success() {
        when(productRepository.findAll()).thenReturn(List.of());
        when(productRepository.save(product)).thenReturn(product);

        Product saved = productService.addProduct(product);

        assertNotNull(saved);
        assertEquals("P101", saved.getId());
        verify(productRepository).save(product);
    }

    @Test
    void addProduct_duplicate_throwsException() {
        when(productRepository.findAll()).thenReturn(List.of(product));

        assertThrows(ProductDuplicateException.class,
                () -> productService.addProduct(product));

        verify(productRepository, never()).save(any());
    }

    // ---------- GET ALL PRODUCTS ----------

    @Test
    void getAllProducts_success() {
        when(productRepository.findAll()).thenReturn(List.of(product));

        List<Product> products = productService.getAllProducts();

        assertEquals(1, products.size());
        verify(productRepository).findAll();
    }

    // ---------- GET PRODUCT BY ID ----------

    @Test
    void getProductById_success() {
        when(productRepository.findAll()).thenReturn(List.of(product));
        when(productRepository.findById("P101")).thenReturn(Optional.of(product));

        Product result = productService.getProductById("P101");

        assertEquals("Laptop", result.getName());
    }

    @Test
    void getProductById_notFound() {
        when(productRepository.findAll()).thenReturn(List.of());

        assertThrows(ProductNotFoundException.class,
                () -> productService.getProductById("P999"));
    }

    // ---------- UPDATE PRODUCT QUANTITY ----------

    @Test
    void updateProductQuantity_success() {
        UpdateResult updateResult = mock(UpdateResult.class);
        when(mongoTemplate.updateMulti(any(Query.class), any(), eq(Product.class)))
                .thenReturn(updateResult);

        String result = productService.updateProductQuantity("Laptop", 20);

        assertEquals("product(s) updated successfully", result);
    }

    // ---------- DELETE PRODUCT ----------

    @Test
    void deleteById_success() {
        doNothing().when(productRepository).deleteById("P101");

        productService.deleteById("P101");

        verify(productRepository).deleteById("P101");
    }

    // ---------- FILTER BY PRICE ----------

    @Test
    void filterByPrice_success() {
        when(productRepository.filterByPrice(10000.0, 60000.0))
                .thenReturn(List.of(product));

        List<Product> products = productService.filterByPrice(10000.0, 60000.0);

        assertEquals(1, products.size());
    }

    // ---------- RESTORE STOCK ----------

    @Test
    void restoreStock_success() {
        when(productRepository.findAll()).thenReturn(List.of(product));
        when(productRepository.findById("P101")).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);

        productService.restoreStock("P101", 5);

        assertEquals(15, product.getQuantity());
    }

    // ---------- REDUCE STOCK ----------

    @Test
    void reduceStock_success() {
        when(productRepository.findAll()).thenReturn(List.of(product));
        when(productRepository.findById("P101")).thenReturn(Optional.of(product));
        when(productRepository.save(any(Product.class))).thenReturn(product);

        productService.reduceStock("P101", 3);

        assertEquals(7, product.getQuantity());
    }

    // ---------- LOW STOCK PRODUCTS ----------

    @Test
    void getLowStockProducts_success() {
        Product lowStock = new Product();
        lowStock.setId("P102");
        lowStock.setName("Mouse");
        lowStock.setPrice(500.0);
        lowStock.setQuantity(2);

        when(productRepository.findAll())
                .thenReturn(Arrays.asList(product, lowStock));

        List<Product> result = productService.getLowStockProducts(5);

        assertEquals(1, result.size());
        assertEquals("Mouse", result.get(0).getName());
    }

    // ---------- TOTAL INVENTORY VALUE ----------

    @Test
    void getTotalInventoryValue_success() {
        when(productRepository.findAll()).thenReturn(List.of(product));

        double total = productService.getTotalInventoryValue();

        assertEquals(50000.0 * 10, total);
    }
}
