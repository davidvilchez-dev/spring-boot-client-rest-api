package com.springboot.apirest.springboot_apirest.service;

import java.util.List;
import java.util.Optional;

import com.springboot.apirest.springboot_apirest.entity.Client;

public interface ClientService {

    List<Client> findAll();

    Optional<Client> findById(Long id);

    Client save(Client client);

    void delete(Client client);

}
