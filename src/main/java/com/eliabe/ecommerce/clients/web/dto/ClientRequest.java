package com.eliabe.ecommerce.clients.web.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClientRequest {
    private Long code;
    @NotBlank(message = "Client name can not be empty")
    @NotNull(message = "Client name can not be empty")
    private String name;
    @NotBlank(message = "Client CPF can not be empty")
    @NotNull(message = "Client CPF can not be empty")
    private String cpf;
    private String street;
    private String houseNumber;
    private String district;
    private String email;
    private String phone;
}
