package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.MovimientoInventarioEntity;

public interface IMovimientoInventarioRepositorio extends JpaRepository<MovimientoInventarioEntity, Long> {

}
