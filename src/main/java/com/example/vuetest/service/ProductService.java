package com.example.vuetest.service;

import com.example.vuetest.entity.Product;
import com.example.vuetest.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findByPcode(Long pcode) {
        return repository.findById(pcode)
                .orElseThrow();
    }
}
