package com.springboot.apirest.springboot_apirest.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.apirest.springboot_apirest.entity.Client;
import com.springboot.apirest.springboot_apirest.service.ClientService;

@RestController
@RequestMapping("/api/v1")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/clients")
    public ResponseEntity<List<Client>> findAll() {
        List<Client> clients = clientService.findAll();

        if (clients.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clients);
    }

    @GetMapping("/client/{id}")
    public ResponseEntity<Client> findById(@PathVariable Long id) {

        Optional<Client> optionalClient = clientService.findById(id);
        if (optionalClient.isPresent()) {
            return ResponseEntity.ok(optionalClient.get());
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping("/client")
    public ResponseEntity<Client> create(@RequestBody Client client) {

        // Asegurar que no se proporcione un Id en la creación
        if (client.getId() != null) {
            return ResponseEntity.badRequest().build();
        }

        Client saved = clientService.save(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/client/{id}")
    public ResponseEntity<Client> update(
            @PathVariable Long id,
            @RequestBody Client clientData) {

        Optional<Client> optionalClient = clientService.findById(id);

        if (optionalClient.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Client client = optionalClient.get();
        client.setName(clientData.getName());
        client.setLastname(clientData.getLastname());

        Client updated = clientService.save(client);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/client/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        Optional<Client> optionalClient = clientService.findById(id);

        if (optionalClient.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        clientService.delete(optionalClient.get());
        return ResponseEntity.noContent().build();
    }

}
