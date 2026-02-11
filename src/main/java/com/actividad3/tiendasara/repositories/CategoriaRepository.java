package com.actividad3.tiendasara.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.actividad3.tiendasara.models.CategoriaDTO;

public interface CategoriaRepository extends JpaRepository<CategoriaDTO, Long> {
}
