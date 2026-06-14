package com.example.locking_demo.service;

import com.example.lockingdemo.model.Product;
import com.example.locking_demo.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public Product reduceStock(Long id) {

        Product product = productRepository.findByIdWithPessimisticLock(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStock() <= 0) {
            throw new RuntimeException("Stock is not enough");
        }

        product.setStock(product.getStock() - 1);

        return product;
    }

    public Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }
}