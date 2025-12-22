package com.eliabe.ecommerce.clients.application.ports.output;

import com.eliabe.ecommerce.clients.domain.model.Client;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;

public interface ClientOutputPort {
    Client save(ClientRequest request);
}
