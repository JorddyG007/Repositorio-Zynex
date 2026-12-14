package com.Zynex.project.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Zynex.project.infraestructura.persistencia.jpa.ProductoProveedorEntity;

public interface IProductoProveedorRepositorio extends JpaRepository<ProductoProveedorEntity, Long> {

}
