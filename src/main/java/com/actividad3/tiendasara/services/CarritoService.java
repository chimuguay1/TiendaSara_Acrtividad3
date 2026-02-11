package com.actividad3.tiendasara.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.actividad3.tiendasara.models.CarritoDTO;
import com.actividad3.tiendasara.repositories.CarritoRepository;

@Service
public class CarritoService {
    private final CarritoRepository carritoRepository;

    public CarritoService(CarritoRepository carritoRepository) {
        this.carritoRepository = carritoRepository;
    }

    public List<CarritoDTO> listar() {
        return carritoRepository.findAll();
    }

    public CarritoDTO buscarPorId(Long id) {
        return carritoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado"));
    }

    public CarritoDTO crear(CarritoDTO carrito) {
        return carritoRepository.save(carrito);
    }

    public CarritoDTO actualizar(Long id, CarritoDTO carrito) {
        CarritoDTO existente = buscarPorId(id);
        existente.setFolioVenta(carrito.getFolioVenta());
        existente.setTotalCompra(carrito.getTotalCompra());
        existente.setEstatus(carrito.getEstatus());
        existente.setFecha(carrito.getFecha());
        return carritoRepository.save(existente);
    }

    public void eliminar(Long id) {
        if (!carritoRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Carrito no encontrado");
        }
        carritoRepository.deleteById(id);
    }
}
