package com.eliabe.ecommerce.clients.application.ports.output;

import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;

import java.util.List;
import java.util.Optional;

public interface ClientOutputPort {
    ClientDTO save(ClientRequest request);
    Optional<ClientDTO> findByCode(Long code);
    List<ClientDTO> findAll();
}
