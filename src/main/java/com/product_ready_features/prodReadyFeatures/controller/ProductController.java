package com.product_ready_features.prodReadyFeatures.controller;

import com.product_ready_features.prodReadyFeatures.dto.ProductDto;
import com.product_ready_features.prodReadyFeatures.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

 private final ProductService productService;

    @GetMapping
    public List<ProductDto> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PostMapping
    public ProductDto createNewProduct(@RequestBody ProductDto input){
        return productService.createNewProduct(input);
    }

    @PutMapping("/{id}")
    public ProductDto updateNewProduct(@PathVariable Long id, @RequestBody ProductDto input){
        return productService.update(id,input);
    }
}
