package com.eliabe.ecommerce.clients.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public record Client(
        Long code,
        String name,
        String cpf,
        String street,
        String houseNumber,
        String district,
        String email,
        String phone) {
}
