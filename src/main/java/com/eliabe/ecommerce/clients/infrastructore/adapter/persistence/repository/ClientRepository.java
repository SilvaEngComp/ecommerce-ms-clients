package com.eliabe.ecommerce.clients.infrastructore.adapter.persistence.repository;

import com.eliabe.ecommerce.clients.infrastructore.adapter.persistence.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {
}
