package com.product.crud.service;

import com.product.crud.dto.ProductListDto;
import com.product.crud.dto.ProductRequestDto;
import com.product.crud.entity.Product;
import java.util.*;

public interface ProductService {

    Product findById(Integer productId);

    void save(ProductRequestDto productRequestDto);

    ProductRequestDto getDetailsById(Integer productId);

    List<ProductListDto> getProductList();

    void update(Integer productId,ProductRequestDto productRequestDto);

    void deleteProduct(Integer productId);
}
