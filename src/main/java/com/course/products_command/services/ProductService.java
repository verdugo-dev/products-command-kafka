package com.course.products_command.services;

import com.course.products_command.models.dto.ProductDto;

public interface ProductService {
    ProductDto create(ProductDto dto);
    
}
