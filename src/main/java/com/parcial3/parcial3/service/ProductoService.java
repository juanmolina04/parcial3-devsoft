package com.parcial3.parcial3.service;

import com.parcial3.parcial3.model.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoService {
    Producto save(Producto producto);
    List<Producto> findAll();
    Optional<Producto> findById(Long id);
    Producto update(Long id, Producto producto);
}
