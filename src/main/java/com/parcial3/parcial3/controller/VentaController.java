package com.parcial3.parcial3.controller;

import com.parcial3.parcial3.model.Venta;
import com.parcial3.parcial3.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    private final VentaService ventaService;

    @Autowired
    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PostMapping
    public ResponseEntity<Venta> create(@RequestBody Venta venta) {
        // Nota: la lógica de actualización de stock correspondería al service;
        // aquí delegamos simplemente al servicio.
        Venta saved = ventaService.save(venta);
        return ResponseEntity.ok(saved);
    }
}
