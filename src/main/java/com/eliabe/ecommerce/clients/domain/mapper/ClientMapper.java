package com.eliabe.ecommerce.clients.domain.mapper;

import com.eliabe.ecommerce.clients.infrastructure.adapter.persistence.entity.ClientEntity;
import com.eliabe.ecommerce.clients.web.dto.ClientDTO;
import com.eliabe.ecommerce.clients.web.dto.ClientRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDTO toDto(ClientEntity entity);
    ClientEntity toEntity(ClientRequest request);
}
