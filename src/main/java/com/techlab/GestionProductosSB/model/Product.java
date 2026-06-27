package com.techlab.GestionProductosSB.model;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Table(name = "product")
@JsonPropertyOrder({"id", "name", "category", "stock", "price"})
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private Integer stock;
    private Double price;
    private LocalDate createdAt;

    @Override
    public String toString() {
        return String.format(
                "ID: %s | %-15s | %-15s | Stock: %d | Precio: $%.2f",
                id,
                name,
                category,
                stock,
                price);
    }
}