package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.CompraEntity;

public interface ICompraRepositorio extends JpaRepository<CompraEntity, Long> {

}
