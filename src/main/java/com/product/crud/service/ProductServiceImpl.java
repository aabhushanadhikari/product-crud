package com.product.crud.service;

import com.product.crud.dto.ProductListDto;
import com.product.crud.dto.ProductRequestDto;
import com.product.crud.dto.ProductResponseDto;
import com.product.crud.entity.Product;
import com.product.crud.exception.AlreadyExistsException;
import com.product.crud.exception.NotFoundException;
import com.product.crud.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    @Override
    public Product findById(Integer productId) {
        return productRepository.findByIdAndIsActiveTrue(productId).orElseThrow(() -> new NotFoundException("Product not found"));
    }

    @Override
    @Transactional
    public void save(ProductRequestDto productRequestDto) {
        boolean exists = validateSKU(productRequestDto.SKU());
        if (exists) {
            throw new AlreadyExistsException("Product with this sku already exists");
        }
        Product product = new Product();
        product.setName(productRequestDto.name());
        product.setDescription(productRequestDto.description());
        product.setCategory(productRequestDto.category());
        product.setPrice(productRequestDto.price());
        product.setSKU(productRequestDto.SKU());
        product.setStatus(productRequestDto.status());
        productRepository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponseDto getDetailsById(Integer productId) {
        Product product = findById(productId);
        return new ProductResponseDto(product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getCategory(),
                product.getSKU(),
                product.getStatus());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductListDto> getProductList(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return productRepository.getProductList(pageable);
    }

    @Override
    @Transactional
    public void update(Integer productId, ProductRequestDto productRequestDto) {
        Product product = findById(productId);
        if (!Objects.equals(productRequestDto.SKU(), product.getSKU())) {
            boolean exists = validateSKU(productRequestDto.SKU());
            if (exists)
                throw new AlreadyExistsException("Product with this sku already exists");
        }
        product.setName(productRequestDto.name());
        product.setDescription(productRequestDto.description());
        product.setCategory(productRequestDto.category());
        product.setSKU(productRequestDto.SKU());
        product.setPrice(productRequestDto.price());
        product.setStatus(productRequestDto.status());
        productRepository.save(product);
    }

    @Override
    @Transactional
    public void deleteProduct(Integer productId) {
        var product = findById(productId);
        product.setActive(false);
        productRepository.save(product);
    }

    private boolean validateSKU(String SKU) {
        return productRepository.existsBySKU(SKU);
    }
}
