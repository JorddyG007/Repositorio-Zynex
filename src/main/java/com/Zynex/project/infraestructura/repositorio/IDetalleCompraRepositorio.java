package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.DetalleCompraEntity;

public interface IDetalleCompraRepositorio extends JpaRepository<DetalleCompraEntity, Long> {

}
