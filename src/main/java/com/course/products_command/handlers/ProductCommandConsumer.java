package com.course.products_command.handlers;

import java.util.function.Consumer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.course.products_command.models.Command;
import com.course.products_command.models.dto.ProductDto;
import com.course.products_command.services.ProductService;

@Configuration 
public class ProductCommandConsumer {
    private static final Logger log = LoggerFactory.getLogger(ProductCommandConsumer.class);

    private final ProductService serivce;
    public ProductCommandConsumer(ProductService productService) {
        this.serivce = productService;
    }


    @Bean 
    public Consumer<Command<ProductDto>> handleCommands() {
        return cmd -> {
            String type = cmd.type() == null ? "" : cmd.type().toUpperCase();

            switch (type) {
                case "CREATE" -> {
                    if (cmd.body() == null) {
                        log.warn("Create Empty body");
                        return;
                    }

                    ProductDto productDto = cmd.body();
                    serivce.create(productDto);
                    log.info("Creating product name={}, price={}", productDto.name(), productDto.price());
                }
                case "UPDATE" -> {
                    log.info("Updating product name={}, price={}", null, null);
                }
                case "DELETE" -> {
                    log.info("Deleteing product");
                }
                case "READ_ALL" -> {
                    log.info("Reading all products");
                }
                case "READ_ONE" -> {
                    log.info("Reading one product");
                }
                default -> {
                    log.warn("Unkown command type={}", type);
                }
            }
        };
    }
}
