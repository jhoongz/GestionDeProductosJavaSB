package com.techlab.GestionProductosSB.mapper;

import com.techlab.GestionProductosSB.dto.request.product.*;
import com.techlab.GestionProductosSB.dto.response.product.*;
import com.techlab.GestionProductosSB.model.Product;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ProductMapper {

    public Product toProduct(ProductAddRequest request) {
        return Product.builder()
                .name(request.getName())
                .category(request.getCategory())
                .stock(request.getStock())
                .price(request.getPrice())
                .createdAt(LocalDate.now())
                .build();
    }

    public ProductResponse toProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .stock(product.getStock())
                .price(product.getPrice())
                .createdAt(product.getCreatedAt())
                .build();
    }

    public ProductSaveResponse toSaveProductResponse(Product product) {
        return ProductSaveResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .stock(product.getStock())
                .price(product.getPrice())
                .createdAt(LocalDate.now())
                .build();
    }

    public void updateProduct(Product product, ProductUpdateRequest request) {
        product.setName(request.getName());
        product.setCategory(request.getCategory());
        product.setStock(request.getStock());
        product.setPrice(request.getPrice());
    }

    public ProductUpdateByIDResponse toUpdateResponse(Product product) {
        return ProductUpdateByIDResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .stock(product.getStock())
                .price(product.getPrice())
                .createdAt(product.getCreatedAt())
                .updatedAt(LocalDate.now())
                .build();
    }

    public void patchProduct(Product product, ProductPatchRequest request) {

        if (request.getName() != null) {
            product.setName(request.getName());
        }

        if (request.getCategory() != null) {
            product.setCategory(request.getCategory());
        }

        if (request.getStock() != null) {
            product.setStock(request.getStock());
        }

        if (request.getPrice() != null) {
            product.setPrice(request.getPrice());
        }
    }

    public ProductPatchByIDResponse toPatchResponse(Product product) {
        return ProductPatchByIDResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .stock(product.getStock())
                .price(product.getPrice())
                .createdAt(product.getCreatedAt())
                .updatedAt(LocalDate.now())
                .build();
    }
}
