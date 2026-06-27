package com.techlab.GestionProductosSB.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@JsonPropertyOrder({"id", "name", "lastname", "email", "address", "phone"})
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String phone;
    private LocalDate createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDate.now();
    }

    @OneToMany(mappedBy = "customer")
    @JsonIgnore
    private List<Order> orders;

    @Override
    public String toString() {
        return String.format(
                "ID: %s | %-15s | %-15s | %-25s | %-20s | Phone: %s | Created: %s",
                id,
                firstName,
                lastName,
                email,
                address,
                phone,
                createdAt);
    }
}
