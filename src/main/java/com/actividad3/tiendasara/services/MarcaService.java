package com.actividad3.tiendasara.services;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.actividad3.tiendasara.models.MarcaDTO;
import com.actividad3.tiendasara.repositories.MarcaRepository;

@Service
public class MarcaService {
    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public List<MarcaDTO> listar() {
        return marcaRepository.findAll();
    }

    public MarcaDTO buscarPorId(Long id) {
        return marcaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca no encontrada"));
    }

    public MarcaDTO crear(MarcaDTO marca) {
        return marcaRepository.save(marca);
    }

    public MarcaDTO actualizar(Long id, MarcaDTO marca) {
        MarcaDTO existente = buscarPorId(id);
        existente.setDescripcion(marca.getDescripcion());
        return marcaRepository.save(existente);
    }

    public void eliminar(Long id) {
        if (!marcaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Marca no encontrada");
        }
        marcaRepository.deleteById(id);
    }
}
