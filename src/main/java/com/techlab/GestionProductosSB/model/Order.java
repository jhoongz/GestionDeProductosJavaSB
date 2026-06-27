package com.techlab.GestionProductosSB.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "orders")
@JsonPropertyOrder({"id", "orderDate", "status", "total", "idCustomer", "idItems"})
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate orderDate;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Double total;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems;

    @JsonIgnore
    public List<OrderItem> getOrderItemsInternal() {
        return orderItems;
    }

    @JsonProperty("items")
    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %s | %s | %-20s | $%.2f | %s | %s ",
                id,
                orderDate,
                status,
                total,
                customer,
                orderItems);
    }

    public void calculateTotal() {
        if(orderItems == null) return;

        total = orderItems.stream()
                .mapToDouble(item -> {
                    item.setSubtotal(item.getQuantity() * item.getUnitPrice());
                    return item.getSubtotal();
                })
                .sum();
    }
}
