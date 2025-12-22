package com.eliabe.ecommerce.clients.application.ports.input;

import com.eliabe.ecommerce.clients.web.dto.ClientDTO;

import java.util.Optional;

@FunctionalInterface
public interface GetClientUseCase {
    Optional<ClientDTO> findById(Long code);
}
