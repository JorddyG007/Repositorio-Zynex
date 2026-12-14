package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.RolEntity;

public interface IRolRepositorio extends JpaRepository<RolEntity, Long> {

}
