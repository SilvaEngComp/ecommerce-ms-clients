package com.eliabe.ecommerce.clients.infrastructure.adapter.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "clients")
@Data
public class ClientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long code;

    @Column(name = "name", length = 100, nullable = false)
    private String name;
    @Column(name = "cpf", length = 11, nullable = false)
    private String cpf;
    @Column(name = "street", length = 100)
    private String street;
    @Column(name = "house_number", length = 10)
    private String houseNumber;
    @Column(name = "district", length = 100)
    private String district;
    @Column(name = "email", length = 150)
    private String email;
    @Column(name = "phone", length = 20)
    private String phone;


}
