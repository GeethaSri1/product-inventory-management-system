package com.example.ProductInventoryManagementSystem.exceptions;
import org.springframework.core.convert.ConverterNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
public class GlobalExceptionHandler
{

    @ExceptionHandler(DuplicateproductIdException.class)
    public ResponseEntity<Map<String,Object>> exceptionMethod(DuplicateproductIdException ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("timestamp", LocalDateTime.now());
        newMap.put("error","DuplicateProductIdException");
        newMap.put("message","Product with same ID exists ");
        return new ResponseEntity<>(newMap, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String,Object>> exceptionMethod1(ProductNotFoundException ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("timestamp",LocalDateTime.now());
        newMap.put("error","ProductNotFoundException");
        newMap.put("message",ex.getMessage());
        return new ResponseEntity<>(newMap, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidQuantityxception.class)
    public ResponseEntity<Map<String,Object>> exceptionMethod2(InvalidQuantityxception ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("timestamp",LocalDateTime.now());
        newMap.put("error","InvalidQuantityException");
        newMap.put("message","Invalid quantity Products");
        return new ResponseEntity<>(newMap, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ProductDuplicateException.class)
    public ResponseEntity<Map<String,Object>> exceptionMethod3( ProductDuplicateException ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("timestamp",LocalDateTime.now());
        newMap.put("error","Product DuplicateException");
        newMap.put("message","product with id already exists");
        return new ResponseEntity<>(newMap, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(OrderNotFoundExcpetion.class)
    public ResponseEntity<Map<String,Object>> exceptionMethod4( OrderNotFoundExcpetion ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("timestamp",LocalDateTime.now());
        newMap.put("error","OrderNot Found Exception");
        newMap.put("message","Order Not found ");
        return new ResponseEntity<>(newMap, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(InsufficientStockException.class)
    public ResponseEntity<Map<String,Object>> exceptionMethod5( InsufficientStockException ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("timestamp",LocalDateTime.now());
        newMap.put("error","InsufficientStockException");
        newMap.put("message","InsufficientStock");
        return new ResponseEntity<>(newMap, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidOrderRequestException.class)
    public ResponseEntity<Map<String,Object>> exceptionMethod5( InvalidOrderRequestException ex) {
        Map<String, Object> newMap = new HashMap<>();
        newMap.put("timestamp",LocalDateTime.now());
        newMap.put("error","InvalidOrderRequestException");
        newMap.put("message","InvalidOrderRequest");
        return new ResponseEntity<>(newMap, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ConverterNotFoundException.class)
    public ResponseEntity<?> handleConverterNotFoundException(ConverterNotFoundException ex) {
        Map<String, Object> errResponse = new HashMap<>();
        errResponse.put("type", ex.getClass().getSimpleName());
        return new ResponseEntity<>(errResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
        Map<String, Object> errResponse = new HashMap<>();
        errResponse.put("message", "This is a generic exception");
        errResponse.put("error", "Internal Server Error");
        errResponse.put("type", ex.getClass().getSimpleName());
        errResponse.put("error message", ex.getMessage());
        errResponse.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        errResponse.put("timestamp", java.time.LocalDateTime.now());
        return new ResponseEntity<>(errResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
