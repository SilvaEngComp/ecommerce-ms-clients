package com.eliabe.ecommerce.clients.web.controller;

import com.eliabe.ecommerce.clients.domain.service.ClientService;
import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import com.eliabe.ecommerce.clients.web.swagger.ClientSwaggerController;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("clients")
@Validated
public class ClientController implements ClientSwaggerController {
    private final ClientService service;


    @Override
    @PostMapping
    public ResponseEntity<ClientDTO> save(ClientRequest request) {
        return ResponseEntity.ok(service.execute(request));
    }


    @Override
    @GetMapping("/{code}")
    public ResponseEntity<ClientDTO> findByCode(Long code) {
        return service.execute(code)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<ClientDTO>> findAllClients(){
        return Optional.ofNullable(this.service.execute()).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }
}
