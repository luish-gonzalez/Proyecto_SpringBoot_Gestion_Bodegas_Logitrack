package com.proyecto.demogestionbodegaslogitrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.demogestionbodegaslogitrack.entities.Bodega;
import com.proyecto.demogestionbodegaslogitrack.entities.Inventario;
import com.proyecto.demogestionbodegaslogitrack.entities.Producto;
import com.proyecto.demogestionbodegaslogitrack.repository.BodegaRepository;
import com.proyecto.demogestionbodegaslogitrack.repository.InventarioRepository;
import com.proyecto.demogestionbodegaslogitrack.repository.ProductoRepository;
import java.util.Optional;

import com.proyecto.demogestionbodegaslogitrack.entities.Producto;
import com.proyecto.demogestionbodegaslogitrack.entities.Bodega;
import com.proyecto.demogestionbodegaslogitrack.repository.ProductoRepository;
import com.proyecto.demogestionbodegaslogitrack.repository.BodegaRepository;
import java.util.Optional;

@Service
public class InventarioService {
    private final InventarioRepository inventarioRepository;
    private final ProductoRepository productoRepository;
    private final BodegaRepository bodegaRepository;

    public InventarioService(
            InventarioRepository inventarioRepository,
            ProductoRepository productoRepository,
            BodegaRepository bodegaRepository) {

        this.inventarioRepository = inventarioRepository;
        this.productoRepository = productoRepository;
        this.bodegaRepository = bodegaRepository;
    }

    public List<Inventario> listarTodos() {
        return inventarioRepository.findAll();
    }

    public Optional<Inventario> guardar(Inventario inventario) {

        Optional<Producto> producto = productoRepository.findById(
                inventario.getProducto().getId());

        Optional<Bodega> bodega = bodegaRepository.findById(
                inventario.getBodega().getId());

        if (producto.isEmpty() || bodega.isEmpty()) {
            return Optional.empty();
        }

        inventario.setProducto(producto.get());
        inventario.setBodega(bodega.get());

        return Optional.of(
                inventarioRepository.save(inventario));
    }

    public Optional<Inventario> buscarPorId(Long id) {
        return inventarioRepository.findById(id);
    }

}