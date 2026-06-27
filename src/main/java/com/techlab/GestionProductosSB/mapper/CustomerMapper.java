package com.techlab.GestionProductosSB.mapper;

import com.techlab.GestionProductosSB.dto.request.customer.*;
import com.techlab.GestionProductosSB.dto.response.customer.*;
import com.techlab.GestionProductosSB.model.Customer;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class CustomerMapper {

    public Customer toCustomer(CustomerAddRequest request) {
        return Customer.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .address(request.getAddress())
                .createdAt(LocalDate.now())
                .build();
    }

    public CustomerResponse toCustomerResponse(Customer customer) {
        return CustomerResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .createdAt(customer.getCreatedAt())
                .build();
    }

    public CustomerSummaryResponse toSummaryResponse(Customer customer) {
        return CustomerSummaryResponse.builder()
                .id(customer.getId())
                .fullName(customer.getFirstName() + " " + customer.getLastName())
                .email(customer.getEmail())
                .build();
    }

    public CustomerSaveResponse toSaveCustomerResponse(Customer customer) {
        return CustomerSaveResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .createdAt(LocalDate.now())
                .build();
    }

    public void updateCustomer(Customer customer, CustomerUpdateRequest request) {
        customer.setFirstName(request.getFirstName());
        customer.setLastName(request.getLastName());
        customer.setEmail(request.getEmail());
        customer.setPhone(request.getPhone());
        customer.setAddress(request.getAddress());
    }

    public CustomerUpdateByIDResponse toUpdateResponse(Customer customer) {
        return CustomerUpdateByIDResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .phone(customer.getPhone())
                .address(customer.getAddress())
                .createdAt(customer.getCreatedAt())
                .updatedAt(LocalDate.now())
                .build();
    }

    public void patchCustomer(Customer customer, CustomerPatchRequest request) {

        if (request.getFirstName() != null) {
            customer.setFirstName(request.getFirstName());
        }

        if (request.getLastName() != null) {
            customer.setLastName(request.getLastName());
        }

        if (request.getEmail() != null) {
            customer.setEmail(request.getEmail());
        }

        if (request.getPhone() != null) {
            customer.setPhone(request.getPhone());
        }

        if (request.getAddress() != null) {
            customer.setAddress(request.getAddress());
        }
    }

    public CustomerPatchByIDResponse toPatchResponse(Customer customer) {
        return CustomerPatchByIDResponse.builder()
                .id(customer.getId())
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .email(customer.getEmail())
                .address(customer.getAddress())
                .phone(customer.getPhone())
                .createdAt(customer.getCreatedAt())
                .updatedAt(LocalDate.now())
                .build();
    }
}