package com.jmgr.first.service;

import com.jmgr.first.model.Product;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductService {

    public Product createProduct(Product product) {
        return product;
    }
}
