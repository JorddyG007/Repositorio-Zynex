package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.VentaEntity;

public interface IVentaRepositorio extends JpaRepository<VentaEntity, Long> {

}
