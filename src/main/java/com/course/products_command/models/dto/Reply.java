package com.course.products_command.models.dto;

public record Reply<T>(String status, String message, T body) {

}
