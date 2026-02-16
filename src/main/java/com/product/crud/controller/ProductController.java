package com.product.crud.controller;

import com.product.crud.dto.ProductListDto;
import com.product.crud.dto.ProductRequestDto;
import com.product.crud.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<String> saveProduct(@RequestBody ProductRequestDto productRequestDto){
        productService.save(productRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Product Created successfully");
    }

    @PutMapping("/{productId}")
    public ResponseEntity<String> updateProduct(@RequestBody ProductRequestDto productRequestDto, @PathVariable Integer productId){
        productService.update(productId,productRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body("Product updated successfully");
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable Integer productId){
        productService.deleteProduct(productId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Product Deleted successfully");
    }

    @GetMapping("/details/{productId}")
    public ResponseEntity<ProductRequestDto> getProductById(@PathVariable Integer productId){
        return ResponseEntity.status(HttpStatus.OK).body(productService.getDetailsById(productId));
    }

    @GetMapping
    public ResponseEntity<List<ProductListDto>> getProductList(){
        return ResponseEntity.status(HttpStatus.OK).body(productService.getProductList());
    }
}
