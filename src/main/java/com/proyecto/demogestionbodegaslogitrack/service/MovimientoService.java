package com.proyecto.demogestionbodegaslogitrack.service;

import java.util.List;


import org.springframework.stereotype.Service;

import com.proyecto.demogestionbodegaslogitrack.entities.Movimiento;
import com.proyecto.demogestionbodegaslogitrack.entities.TipoMovimiento;
import com.proyecto.demogestionbodegaslogitrack.repository.MovimientoRepository;
import com.proyecto.demogestionbodegaslogitrack.entities.Inventario;
import com.proyecto.demogestionbodegaslogitrack.repository.InventarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MovimientoService {
    private final MovimientoRepository movimientoRepository;
    private final InventarioRepository inventarioRepository;;

    public MovimientoService(
            MovimientoRepository movimientoRepository,
            InventarioRepository inventarioRepository) {

        this.movimientoRepository = movimientoRepository;
        this.inventarioRepository = inventarioRepository;
    }

    private Inventario buscarInventario(
            Long productoId,
            Long bodegaId) {

        return inventarioRepository.findAll()
                .stream()
                .filter(i -> i.getProducto().getId().equals(productoId)
                        &&
                        i.getBodega().getId().equals(bodegaId))
                .findFirst()
                .orElse(null);
    }

    public List<Movimiento> listarTodos() {
        return movimientoRepository.findAll();
    }

    public Movimiento guardar(Movimiento movimiento) {

        if (movimiento.getTipoMovimiento() == TipoMovimiento.ENTRADA) {

            Inventario inventario = buscarInventario(
                    movimiento.getProducto().getId(),
                    movimiento.getBodegaDestino().getId());

            if (inventario != null) {
                inventario.setCantidad(
                        inventario.getCantidad()
                                + movimiento.getCantidad());

                inventarioRepository.save(inventario);
            }

        }

        if (movimiento.getTipoMovimiento() == TipoMovimiento.SALIDA) {

            Inventario inventario = buscarInventario(
                    movimiento.getProducto().getId(),
                    movimiento.getBodegaOrigen().getId());

            if (inventario != null) {

                if (inventario.getCantidad() < movimiento.getCantidad()) {

                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Stock insuficiente para realizar la salida");
                }

                inventario.setCantidad(
                        inventario.getCantidad()
                                - movimiento.getCantidad());

                inventarioRepository.save(inventario);
            }

        }

        if (movimiento.getTipoMovimiento() == TipoMovimiento.TRANSFERENCIA) {

            Inventario origen = buscarInventario(
                    movimiento.getProducto().getId(),
                    movimiento.getBodegaOrigen().getId());

            Inventario destino = buscarInventario(
                    movimiento.getProducto().getId(),
                    movimiento.getBodegaDestino().getId());

            if (origen != null && destino != null) {

                if (origen.getCantidad() < movimiento.getCantidad()) {

                    throw new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Stock insuficiente en bodega origen");
                }

                origen.setCantidad(
                        origen.getCantidad()
                                - movimiento.getCantidad());

                destino.setCantidad(
                        destino.getCantidad()
                                + movimiento.getCantidad());

                inventarioRepository.save(origen);
                inventarioRepository.save(destino);
            }

        }

        return movimientoRepository.save(movimiento);
    }

}