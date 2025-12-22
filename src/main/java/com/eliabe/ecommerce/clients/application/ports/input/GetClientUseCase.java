package com.eliabe.ecommerce.clients.application.ports.input;

import com.eliabe.ecommerce.clients.domain.model.Client;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;

import java.util.Optional;

@FunctionalInterface
public interface GetClientUseCase {
    Optional<Client> findById(Long code);
}
