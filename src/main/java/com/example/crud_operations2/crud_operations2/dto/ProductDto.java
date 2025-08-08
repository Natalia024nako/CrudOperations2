package com.example.crud_operations2.crud_operations2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductDto {

    @NotBlank
    // eshte per string, dhe tregon qe fusha nuk duhet te jete null
    private String name;

    @Positive
    //perdoret per tipe numerike dhe tregon qe vleser duhet te jete me e madhe se 0 ose pozitive
    private double price;

    @Positive
    private double discountPercentage;

}
