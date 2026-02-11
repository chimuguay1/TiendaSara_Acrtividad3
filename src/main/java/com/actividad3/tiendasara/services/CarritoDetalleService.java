package com.actividad3.tiendasara.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.actividad3.tiendasara.models.CarritoDTO;
import com.actividad3.tiendasara.models.CarritoDetalleDTO;
import com.actividad3.tiendasara.models.ProductoDTO;
import com.actividad3.tiendasara.repositories.CarritoDetalleRepository;
import com.actividad3.tiendasara.repositories.CarritoRepository;
import com.actividad3.tiendasara.repositories.ProductoRepository;

@Service
public class CarritoDetalleService {
    private final CarritoDetalleRepository carritoDetalleRepository;
    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    public CarritoDetalleService(CarritoDetalleRepository carritoDetalleRepository, CarritoRepository carritoRepository, ProductoRepository productoRepository) {
        this.carritoDetalleRepository = carritoDetalleRepository;
        this.carritoRepository = carritoRepository;
        this.productoRepository = productoRepository;
    }

    public List<CarritoDetalleDTO> listar() {
        return carritoDetalleRepository.findAll();
    }

    public CarritoDetalleDTO buscarPorId(Long id) {
        return carritoDetalleRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Detalle no encontrado"));
    }

    public CarritoDetalleDTO crear(CarritoDetalleDTO detalle) {
        aplicarRelaciones(detalle);
        return carritoDetalleRepository.save(detalle);
    }

    public CarritoDetalleDTO actualizar(Long id, CarritoDetalleDTO detalle) {
        CarritoDetalleDTO existente = buscarPorId(id);
        existente.setCarrito(resolverCarrito(detalle.getCarrito()));
        existente.setProducto(resolverProducto(detalle.getProducto()));
        existente.setCantidad(detalle.getCantidad());
        existente.setSubtotal(detalle.getSubtotal());
        return carritoDetalleRepository.save(existente);
    }

    public void eliminar(Long id) {
        if (!carritoDetalleRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Detalle no encontrado");
        }
        carritoDetalleRepository.deleteById(id);
    }

    private void aplicarRelaciones(CarritoDetalleDTO detalle) {
        detalle.setCarrito(resolverCarrito(detalle.getCarrito()));
        detalle.setProducto(resolverProducto(detalle.getProducto()));
    }

    private CarritoDTO resolverCarrito(CarritoDTO carrito) {
        if (carrito == null || carrito.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Carrito requerido");
        }
        return carritoRepository.findById(carrito.getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Carrito no encontrado"));
    }

    private ProductoDTO resolverProducto(ProductoDTO producto) {
        if (producto == null || producto.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Producto requerido");
        }
        return productoRepository.findById(producto.getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Producto no encontrado"));
    }
}
