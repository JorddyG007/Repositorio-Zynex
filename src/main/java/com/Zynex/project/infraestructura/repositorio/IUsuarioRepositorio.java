package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.UsuarioEntity;

public interface IUsuarioRepositorio extends JpaRepository<UsuarioEntity, Long> {

}
