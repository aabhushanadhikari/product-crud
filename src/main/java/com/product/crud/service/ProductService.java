package com.product.crud.service;

import com.product.crud.dto.ProductListDto;
import com.product.crud.dto.ProductRequestDto;
import com.product.crud.dto.ProductResponseDto;
import com.product.crud.entity.Product;
import org.springframework.data.domain.Page;

import java.util.*;

public interface ProductService {

    Product findById(Integer productId);

    void save(ProductRequestDto productRequestDto);

    ProductResponseDto getDetailsById(Integer productId);

    Page<ProductListDto> getProductList(int page,int size);

    void update(Integer productId,ProductRequestDto productRequestDto);

    void deleteProduct(Integer productId);
}
