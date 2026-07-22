package com.proyecto.demogestionbodegaslogitrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.demogestionbodegaslogitrack.entities.Producto;
import com.proyecto.demogestionbodegaslogitrack.repository.ProductoRepository;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Optional<Producto> actualizar(Long id, Producto datosNuevos) {

        return productoRepository.findById(id)
                .map(productoExistente -> {

                    productoExistente.setNombre(datosNuevos.getNombre());
                    productoExistente.setCategoria(datosNuevos.getCategoria());
                    productoExistente.setPrecio(datosNuevos.getPrecio());

                    return productoRepository.save(productoExistente);
                });
    }

    public boolean eliminar(Long id) {

        if (!productoRepository.existsById(id)) {
            return false;
        }

        productoRepository.deleteById(id);
        return true;
    }

}