package com.eliabe.ecommerce.clients.domain.service;

import com.eliabe.ecommerce.clients.application.ports.input.CreateClientUseCase;
import com.eliabe.ecommerce.clients.application.ports.input.FindAllClientUseCase;
import com.eliabe.ecommerce.clients.application.ports.input.GetClientUseCase;
import com.eliabe.ecommerce.clients.application.ports.output.ClientOutputPort;
import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientService implements CreateClientUseCase, GetClientUseCase, FindAllClientUseCase {
    private final ClientOutputPort outputPort;
    @Override
    public ClientDTO execute(ClientRequest request) {
        return outputPort.save(request);
    }

    @Override
    public Optional<ClientDTO> execute(Long code) {
        return outputPort.findByCode(code);
    }

    @Override
    public List<ClientDTO> execute() {
        return outputPort.findAll();
    }
}
