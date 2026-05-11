package com.eliabe.ecommerce.clients.infrastructure.adapter.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eliabe.ecommerce.clients.infrastructure.adapter.persistence.entity.ClientEntity;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {
}
