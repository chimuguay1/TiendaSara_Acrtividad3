package com.actividad3.tiendasara.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.actividad3.tiendasara.models.CategoriaDTO;
import com.actividad3.tiendasara.repositories.CategoriaRepository;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaDTO> listar() {
        return categoriaRepository.findAll();
    }

    public CategoriaDTO buscarPorId(Long id) {
        return categoriaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria no encontrada"));
    }

    public CategoriaDTO crear(CategoriaDTO categoria) {
        return categoriaRepository.save(categoria);
    }

    public CategoriaDTO actualizar(Long id, CategoriaDTO categoria) {
        CategoriaDTO existente = buscarPorId(id);
        existente.setDescripcion(categoria.getDescripcion());
        return categoriaRepository.save(existente);
    }

    public void eliminar(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoria no encontrada");
        }
        categoriaRepository.deleteById(id);
    }
}
