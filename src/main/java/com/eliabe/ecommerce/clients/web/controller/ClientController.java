package com.eliabe.ecommerce.clients.web.controller;

import com.eliabe.ecommerce.clients.domain.service.ClientService;
import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import com.eliabe.ecommerce.clients.web.swagger.ClientSwaggerController;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.swing.text.html.Option;
import java.util.Optional;

@RequiredArgsConstructor

public class ClientController implements ClientSwaggerController {
    private final ClientService service;
    @Override
    public ResponseEntity<ClientDTO> save(ClientRequest request) {
        return ResponseEntity.ok(service.execute(request));
    }

    @Override
    public ResponseEntity<ClientDTO> findByCode(Long code) {
        return service.execute(code)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }
}
