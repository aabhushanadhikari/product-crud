package com.product.crud.repository;

import com.product.crud.dto.ProductListDto;
import com.product.crud.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    Boolean existsBySKU(String sku);

    @Query("""
    SELECT NEW com.product.crud.dto.ProductListDto(
    p.id,
    p.name,
    p.description,
    p.price,
    p.category,
    p.SKU,
    p.status
    ) FROM Product p WHERE p.isActive =true
""")
    List<ProductListDto> getProductList();
}
