package com.eliabe.ecommerce.clients.web.swagger;

import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


public interface ClientSwaggerController {


    public ResponseEntity<ClientDTO> save(@RequestBody ClientRequest request);


    public ResponseEntity<ClientDTO> findByCode(@PathVariable Long code);

    public ResponseEntity<List<ClientDTO>> findAllClients();
}
