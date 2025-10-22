package com.product_ready_features.prodReadyFeatures.service;

import com.product_ready_features.prodReadyFeatures.dto.ProductDto;
import com.product_ready_features.prodReadyFeatures.entity.ProductEntity;
import com.product_ready_features.prodReadyFeatures.exception.ResourceNotFoundException;
import com.product_ready_features.prodReadyFeatures.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.antlr.v4.runtime.RecognitionException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ModelMapper modelMapper;

    private final ProductRepository productRepository;

    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream().map(productEntity -> modelMapper.map(productEntity,ProductDto.class))
                .collect(Collectors.toList());
    }

    public ProductDto getProductById(Long id) {
       ProductEntity productEntity = productRepository.findById(id)
               .orElseThrow(()-> new ResourceNotFoundException("Product not found with id : "+id));
       return modelMapper.map(productEntity,ProductDto.class);
    }

    public ProductDto createNewProduct(ProductDto input) {
        ProductEntity productEntity = modelMapper.map(input,ProductEntity.class);
        ProductEntity savedEntity = productRepository.save(productEntity);
        return modelMapper.map(savedEntity,ProductDto.class);
    }

    public ProductDto update(Long id, ProductDto input) {
        ProductEntity old = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found with id : "+id));
        input.setId(id);
        modelMapper.map(input,old);
        ProductEntity saved = productRepository.save(old);
        return modelMapper.map(saved,ProductDto.class);
    }
}
