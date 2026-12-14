package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.ProveedorEntity;

public interface IProveedorRepositorio extends JpaRepository<ProveedorEntity, Long> {

}
