package com.actividad3.tiendasara.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.actividad3.tiendasara.models.CategoriaDTO;
import com.actividad3.tiendasara.models.MarcaDTO;
import com.actividad3.tiendasara.models.ProductoDTO;
import com.actividad3.tiendasara.repositories.CategoriaRepository;
import com.actividad3.tiendasara.repositories.MarcaRepository;
import com.actividad3.tiendasara.repositories.ProductoRepository;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final MarcaRepository marcaRepository;

    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository, MarcaRepository marcaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
        this.marcaRepository = marcaRepository;
    }

    public List<ProductoDTO> listar() {
        return productoRepository.findAll();
    }

    public ProductoDTO buscarPorId(Long id) {
        return productoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
    }

    public ProductoDTO crear(ProductoDTO producto) {
        aplicarRelaciones(producto);
        return productoRepository.save(producto);
    }

    public ProductoDTO actualizar(Long id, ProductoDTO producto) {
        ProductoDTO existente = buscarPorId(id);
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setCantidad(producto.getCantidad());
        existente.setCategoria(resolverCategoria(producto.getCategoria()));
        existente.setMarca(resolverMarca(producto.getMarca()));
        return productoRepository.save(existente);
    }

    public ProductoDTO actualizarParcial(Long id, Map<String, Object> cambios) {
        ProductoDTO producto = buscarPorId(id);

        if (cambios.containsKey("descripcion")) {
            producto.setDescripcion(String.valueOf(cambios.get("descripcion")));
        }
        if (cambios.containsKey("precio")) {
            producto.setPrecio(new BigDecimal(String.valueOf(cambios.get("precio"))));
        }
        if (cambios.containsKey("cantidad")) {
            producto.setCantidad(Integer.parseInt(String.valueOf(cambios.get("cantidad"))));
        }
        if (cambios.containsKey("idCategoria")) {
            Long idCategoria = Long.valueOf(String.valueOf(cambios.get("idCategoria")));
            producto.setCategoria(buscarCategoria(idCategoria));
        }
        if (cambios.containsKey("idMarca")) {
            Long idMarca = Long.valueOf(String.valueOf(cambios.get("idMarca")));
            producto.setMarca(buscarMarca(idMarca));
        }

        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
        }
        productoRepository.deleteById(id);
    }

    private void aplicarRelaciones(ProductoDTO producto) {
        producto.setCategoria(resolverCategoria(producto.getCategoria()));
        producto.setMarca(resolverMarca(producto.getMarca()));
    }

    private CategoriaDTO resolverCategoria(CategoriaDTO categoria) {
        if (categoria == null || categoria.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria requerida");
        }
        return buscarCategoria(categoria.getId());
    }

    private MarcaDTO resolverMarca(MarcaDTO marca) {
        if (marca == null || marca.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Marca requerida");
        }
        return buscarMarca(marca.getId());
    }

    private CategoriaDTO buscarCategoria(Long id) {
        return categoriaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Categoria no encontrada"));
    }

    private MarcaDTO buscarMarca(Long id) {
        return marcaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Marca no encontrada"));
    }
}
