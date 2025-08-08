package com.example.crud_operations2.crud_operations2.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id){
        super("Produti me ID:" + id + "nuk u gjet.");
    }
}
