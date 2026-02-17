package com.product.crud.dto;

import com.product.crud.enums.Status;

public record ProductResponseDto(
        Integer id ,

        String name,

        String description,

        Double price,

        String category,

        String SKU,

        Status status
) {
}
