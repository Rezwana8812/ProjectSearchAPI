package com.example.productsearch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getProductsByCategory(String category){
        return repo.findByCategory(category);
    }

    public List<Product> getProductsByPriceRange(double min,double max){
        return repo.findByPriceBetween(min, max);
    }

    public List<Product> getSortedProducts(){
        return repo.sortProductsByPrice();
    }

    public List<Product> getExpensiveProducts(double price){
        return repo.findExpensiveProducts(price);
    }

    public Product addProduct(Product product){
        return repo.save(product);
    }
}