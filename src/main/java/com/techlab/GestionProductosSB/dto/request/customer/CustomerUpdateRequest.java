package com.techlab.GestionProductosSB.dto.request.customer;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerUpdateRequest {

    @NotNull
    @NotBlank(message = "El Nombre es obligatorio")
    private String firstName;

    @NotNull
    @NotBlank(message = "El Apellido es obligatorio")
    private String lastName;

    @NotNull
    @NotBlank(message = "El E-Mail es obligatorio")
    @Email
    private String email;

    @NotNull
    @NotBlank(message = "La Dirección es obligatoria")
    private String address;

    @NotNull
    @NotBlank(message = "El Teléfono es obligatorio")
    private String phone;
}
