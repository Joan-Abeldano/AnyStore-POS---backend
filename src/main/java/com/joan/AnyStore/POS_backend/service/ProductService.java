package com.joan.AnyStore.POS_backend.service;

import com.joan.AnyStore.POS_backend.dtos.request.ProductRequest;
import com.joan.AnyStore.POS_backend.model.Product;
import com.joan.AnyStore.POS_backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public void addProduct(ProductRequest request) {
        Product product =
    }
}
