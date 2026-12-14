package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.CategoriaEntity;

public interface ICategoriaRepositorio extends JpaRepository<CategoriaEntity, Long> {

}
