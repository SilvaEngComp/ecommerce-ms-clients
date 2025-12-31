package com.eliabe.ecommerce.clients.application.ports.input;

import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;

import java.util.List;

@FunctionalInterface
public interface FindAllClientUseCase {
    List<ClientDTO> execute();
}
