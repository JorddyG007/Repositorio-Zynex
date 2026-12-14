package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.DireccionClienteEntity;

public interface IDireccionClienteRepositorio extends JpaRepository<DireccionClienteEntity, Long> {

}
