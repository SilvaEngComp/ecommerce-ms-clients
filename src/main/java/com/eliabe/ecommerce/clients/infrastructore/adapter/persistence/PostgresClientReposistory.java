package com.eliabe.ecommerce.clients.infrastructore.adapter.persistence;


import com.eliabe.ecommerce.clients.application.ports.output.ClientOutputPort;
import com.eliabe.ecommerce.clients.domain.mapper.ClientMapper;
import com.eliabe.ecommerce.clients.infrastructore.adapter.persistence.repository.ClientRepository;
import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class PostgresClientReposistory implements ClientOutputPort {
    private final ClientRepository repository;
    private final ClientMapper mapper;
    @Override
    public ClientDTO save(ClientRequest request) {
        return Optional.of(request)
                .map(mapper::toEntity)
                .map(repository::save)
                .map(mapper::toDto)
                .orElseThrow();

    }

    @Override
    public Optional<ClientDTO> findByCode(Long code) {
        return repository.findById(code).map(mapper::toDto);
    }

    @Override
    public List<ClientDTO> findAll() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }
}
