package com.actividad3.tiendasara.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.actividad3.tiendasara.models.CarritoDTO;

public interface CarritoRepository extends JpaRepository<CarritoDTO, Long> {
}
