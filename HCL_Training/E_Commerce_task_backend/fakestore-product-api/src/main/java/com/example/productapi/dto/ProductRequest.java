package com.example.productapi.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
    @NotBlank(message = "Title is required") @Size(max = 120, message = "Title must not exceed 120 characters") String title,
    @NotNull(message = "Price is required") @DecimalMin(value = "0.01", message = "Price must be greater than zero") @Digits(integer = 10, fraction = 2, message = "Price supports up to 10 integer and 2 decimal digits") BigDecimal price,
    @NotBlank(message = "Description is required") @Size(max = 1000, message = "Description must not exceed 1000 characters") String description,
    @NotBlank(message = "Category is required") @Size(max = 80, message = "Category must not exceed 80 characters") String category,
    @Size(max = 500, message = "Image URL must not exceed 500 characters") String image
) {}
