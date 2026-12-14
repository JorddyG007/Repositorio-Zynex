package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.MarcaEntity;

public interface IMarcaRepositorio extends JpaRepository<MarcaEntity, Long> {

}
