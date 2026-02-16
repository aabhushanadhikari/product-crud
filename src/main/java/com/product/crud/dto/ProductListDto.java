package com.product.crud.dto;

import com.product.crud.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ProductListDto {
    private Integer id;
    private String name;
    private String description;
    private Double price;
    private String category;
    private String SKU;
    private Status status;
}
