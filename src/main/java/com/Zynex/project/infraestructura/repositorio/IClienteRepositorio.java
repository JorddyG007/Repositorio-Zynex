package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.ClienteEntity;

public interface IClienteRepositorio extends JpaRepository<ClienteEntity, Long> {

}
