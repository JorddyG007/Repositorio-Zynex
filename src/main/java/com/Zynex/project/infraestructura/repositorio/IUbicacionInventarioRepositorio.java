package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.UbicacionInventarioEntity;

public interface IUbicacionInventarioRepositorio extends JpaRepository<UbicacionInventarioEntity, Long> {

}
