package com.techlab.GestionProductosSB.dto.response.product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSaveResponse {
    private Long id;

    private String name;
    private String category;
    private Integer stock;
    private Double price;
    private LocalDate createdAt;
}
