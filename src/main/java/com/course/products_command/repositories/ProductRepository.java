package com.course.products_command.repositories;

import org.springframework.data.repository.CrudRepository;

import com.course.products_command.entities.Product;

public interface ProductRepository extends CrudRepository<Product, Long> {

}
