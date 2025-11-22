package com.parcial3.parcial3.service.impl;

import com.parcial3.parcial3.model.Venta;
import com.parcial3.parcial3.repository.VentaRepository;
import com.parcial3.parcial3.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;

    @Autowired
    public VentaServiceImpl(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    @Override
    public Venta save(Venta venta) {
        return ventaRepository.save(venta);
    }

    @Override
    public List<Venta> findAll() {
        return ventaRepository.findAll();
    }
}
