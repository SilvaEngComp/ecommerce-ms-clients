package com.eliabe.ecommerce.clients.web.dto;

public record ClientDTO(
        Long code,
        String name,
        String cpf,
        String street,
        String houseNumber,
        String district,
        String email,
        String phone) {
}
