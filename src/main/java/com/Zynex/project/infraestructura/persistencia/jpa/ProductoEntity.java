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
@Table(name = "producto")
public class ProductoEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String codigo;
	private String nombre;
	private String marca;
	private BigDecimal precio;
	private int stock;
	private int stockMinimo;
	private boolean activo;
	private String descripcion;

	@ManyToOne
	@JoinColumn(name = "categoria_id")
	private CategoriaEntity categoria;
}
