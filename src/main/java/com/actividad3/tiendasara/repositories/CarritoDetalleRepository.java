package com.actividad3.tiendasara.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.actividad3.tiendasara.models.CarritoDetalleDTO;

public interface CarritoDetalleRepository extends JpaRepository<CarritoDetalleDTO, Long> {
}
