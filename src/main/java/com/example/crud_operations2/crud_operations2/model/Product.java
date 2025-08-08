package com.example.crud_operations2.crud_operations2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Product {
    private Long id;
    private String name;
    private String description;
    private double price;
}
