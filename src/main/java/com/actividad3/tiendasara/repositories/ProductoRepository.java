package com.actividad3.tiendasara.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.actividad3.tiendasara.models.ProductoDTO;

public interface ProductoRepository extends JpaRepository<ProductoDTO, Long> {
}
