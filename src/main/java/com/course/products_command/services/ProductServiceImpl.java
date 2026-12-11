package com.course.products_command.services;

import org.springframework.stereotype.Service;

import com.course.products_command.entities.Product;
import com.course.products_command.models.dto.ProductDto;
import com.course.products_command.models.mapper.Mappers;
import com.course.products_command.repositories.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public ProductDto create(ProductDto dto) {
        Product productNew = productRepository.save(Mappers.toEntity(dto));
        return Mappers.toDto(productNew);
    }

}
