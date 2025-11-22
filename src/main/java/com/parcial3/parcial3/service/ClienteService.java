package com.parcial3.parcial3.service;

import com.parcial3.parcial3.model.Cliente;
import java.util.List;
import java.util.Optional;

public interface ClienteService {
    Cliente save(Cliente cliente);
    List<Cliente> findAll();
    Optional<Cliente> findById(Long id);
    Cliente update(Long id, Cliente cliente);
}
