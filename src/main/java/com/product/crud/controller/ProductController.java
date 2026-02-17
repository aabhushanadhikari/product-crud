package com.product.crud.controller;

import com.product.crud.dto.ProductListDto;
import com.product.crud.dto.ProductRequestDto;
import com.product.crud.dto.ProductResponseDto;
import com.product.crud.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<String> saveProduct(@RequestBody @Valid ProductRequestDto productRequestDto) {
        productService.save(productRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Product Created successfully");
    }

    @PutMapping("/{productId}")
    public ResponseEntity<String> updateProduct(@RequestBody @Valid ProductRequestDto productRequestDto, @PathVariable Integer productId) {
        productService.update(productId, productRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body("Product updated successfully");
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable Integer productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/details/{productId}")
    public ResponseEntity<ProductResponseDto> getProductById(@PathVariable Integer productId) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.getDetailsById(productId));
    }

    @GetMapping
    public ResponseEntity<Page<ProductListDto>> getProductList(@RequestParam(defaultValue = "0") int page,
                                                               @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.status(HttpStatus.OK).body(productService.getProductList(page, size));
    }
}
