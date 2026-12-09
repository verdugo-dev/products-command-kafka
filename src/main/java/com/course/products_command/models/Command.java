package com.course.products_command.models;

public record Command<T>(String type, Long id, T body) {

}
