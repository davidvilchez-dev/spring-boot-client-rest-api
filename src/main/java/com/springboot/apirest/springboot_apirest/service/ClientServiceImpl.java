package com.springboot.apirest.springboot_apirest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.springboot.apirest.springboot_apirest.entity.Client;
import com.springboot.apirest.springboot_apirest.repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

    private final ClientRepository clientRepository;

    public ClientServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Client> findById(Long id) {

        return clientRepository.findById(id);
    }

    @Transactional
    @Override
    public Client save(Client client) {
        return clientRepository.save(client);
    }

    @Transactional
    @Override
    public void delete(Client client) {

        clientRepository.delete(client);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Client> findAll() {

        return clientRepository.findAll();

    }

}
