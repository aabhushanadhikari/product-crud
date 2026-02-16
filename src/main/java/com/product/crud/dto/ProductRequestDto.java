package com.product.crud.dto;

import com.product.crud.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequestDto(

        Integer id ,

        @NotBlank(message = "Name is required")
        String name,

        @NotBlank(message = "Description is required")
        String description,

        @NotNull
        Double price,

        @NotBlank(message = "Category is required")
        String category,

        @NotBlank(message = "SKU is required")
        String SKU,

        @NotNull
        Status status

) {
}
