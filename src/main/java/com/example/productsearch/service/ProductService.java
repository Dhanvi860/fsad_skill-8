package com.example.productsearch.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.productsearch.model.Product;
import com.example.productsearch.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<Product> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public List<Product> filterByPrice(double min, double max) {
        return repo.findByPriceBetween(min, max);
    }

    public List<Product> getSortedProducts() {
        return repo.findProductsSortedByPrice();
    }

    public List<Product> getExpensiveProducts(double price) {
        return repo.findExpensiveProducts(price);
    }

    public Product saveProduct(Product product) {
        return repo.save(product);
    }
}