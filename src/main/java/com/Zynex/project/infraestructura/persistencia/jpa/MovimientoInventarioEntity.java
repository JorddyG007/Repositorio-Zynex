package com.Zynex.project.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Table(name = "movimiento_inventario")
public class MovimientoInventarioEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String tipo;
	private int cantidad;
	private LocalDateTime fecha = LocalDateTime.now();
	private String observacion;

	@ManyToOne
	@JoinColumn(name = "almacen_id")
	private AlmacenEntity almacen;
	
	@ManyToOne
	@JoinColumn(name = "producto_id")
	private ProductoEntity producto;
}
