package com.parcial3.parcial3.service;

import com.parcial3.parcial3.model.Venta;
import java.util.List;

public interface VentaService {
    Venta save(Venta venta);
    List<Venta> findAll();
}
