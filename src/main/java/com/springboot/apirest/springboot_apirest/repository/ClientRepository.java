package com.springboot.apirest.springboot_apirest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.apirest.springboot_apirest.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
