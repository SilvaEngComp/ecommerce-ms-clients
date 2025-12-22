package com.eliabe.ecommerce.clients.web.swagger;

import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("clients")
@Validated
public interface ClientSwaggerController {

    @PostMapping
    public ResponseEntity<ClientDTO> save(@RequestBody ClientRequest request);

    @GetMapping("{code}")
    public ResponseEntity<ClientDTO> findByCode(@RequestParam Long code);
}
