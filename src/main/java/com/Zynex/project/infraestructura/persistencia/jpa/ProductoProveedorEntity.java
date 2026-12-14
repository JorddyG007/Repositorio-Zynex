package com.Zynex.project.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "producto_proveedor")
public class ProductoProveedorEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private BigDecimal precioCompra;
	private String codigoProveedor;

	@ManyToOne
	@JoinColumn(name = "proveedor_id")
	private ProveedorEntity proveedor;
	
	@ManyToOne
	@JoinColumn(name = "producto_id")
	private ProductoEntity producto;
}
