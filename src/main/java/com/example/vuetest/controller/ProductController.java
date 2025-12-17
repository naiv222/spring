package com.example.vuetest.controller;

import com.example.vuetest.entity.Product;
import com.example.vuetest.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:8081")
public class ProductController {

    private final ProductService service;

    @GetMapping
    public List<Product> getproducts(){
        return service.findAll();
    }

    @GetMapping("/{pcode}")
    public Product getproduct(@PathVariable Long pcode){
        return service.findByPcode(pcode);
    }
}
