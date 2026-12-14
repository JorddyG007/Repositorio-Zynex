package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.MetodoPagoEntity;

public interface IMetodoPagoRepositorio extends JpaRepository<MetodoPagoEntity, Long> {

}
