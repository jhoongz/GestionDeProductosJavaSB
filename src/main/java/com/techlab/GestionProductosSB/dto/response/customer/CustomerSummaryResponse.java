package com.techlab.GestionProductosSB.dto.response.customer;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerSummaryResponse {

    private Long id;
    private String fullName;
    private String email;
}
