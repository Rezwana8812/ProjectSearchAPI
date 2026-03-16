package com.example.productsearch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.productsearch.entity.Product;
import com.example.productsearch.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product){
        return service.addProduct(product);
    }

    // Category search
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category){
        return service.getProductsByCategory(category);
    }

    // Price filter
    @GetMapping("/filter")
    public List<Product> getByPriceRange(@RequestParam double min,
                                         @RequestParam double max){
        return service.getProductsByPriceRange(min, max);
    }

    // Sorted products
    @GetMapping("/sorted")
    public List<Product> getSortedProducts(){
        return service.getSortedProducts();
    }

    // Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price){
        return service.getExpensiveProducts(price);
    }
}