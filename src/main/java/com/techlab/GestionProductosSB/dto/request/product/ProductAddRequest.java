package com.techlab.GestionProductosSB.dto.request.product;

import lombok.*;
import jakarta.validation.constraints.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductAddRequest {
    @NotNull
    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotNull
    @NotBlank(message = "La categoria es obligatoria")
    private String category;

    @NotNull
    @NotBlank(message = "El Stock es obligatorio")
    private Integer stock;

    @NotNull
    @NotBlank(message = "El precio es obligatorio")
    private Double price;
}
