package com.course.products_command.services;

import org.springframework.stereotype.Service;

import com.course.products_command.entities.Product;
import com.course.products_command.models.dto.ProductDto;
import com.course.products_command.repositories.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductDto create(ProductDto dto) {
        Product product = new Product(dto.name(), dto.price());
        Product productNew = productRepository.save(product);
        return new ProductDto(productNew.getId(), productNew.getName(), productNew.getPrice());
    }

}
