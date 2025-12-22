package com.eliabe.ecommerce.clients.application.ports.input;

import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;

@FunctionalInterface
public interface CreateClientUseCase {
    ClientDTO execute(ClientRequest request);
}
