package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.DetalleVentaEntity;

public interface IDetalleVentaRepositorio extends JpaRepository<DetalleVentaEntity, Long> {

}
