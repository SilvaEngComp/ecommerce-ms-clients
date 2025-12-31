package com.eliabe.ecommerce.clients.web.swagger;

import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Operation with success"),
        @ApiResponse(responseCode = "400", description = "Invalid parameter"),
})
public interface ClientSwaggerController {

    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "created with success"),
    })
    public ResponseEntity<ClientDTO> save(@RequestBody ClientRequest request);


    public ResponseEntity<ClientDTO> findByCode(@PathVariable Long code);

    public ResponseEntity<List<ClientDTO>> findAllClients();
}
