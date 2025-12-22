package com.eliabe.ecommerce.clients.application.ports.input;

import com.eliabe.ecommerce.clients.domain.model.Client;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;

@FunctionalInterface
public interface CreateClientUseCase {
    Client save(ClientRequest request);
}
