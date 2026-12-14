package com.Zynex.project.infraestructura.persistencia.jpa;

import java.io.Serializable;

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
@Table(name = "ubicacion_inventario")
public class UbicacionInventarioEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private int stock;

	@ManyToOne
	@JoinColumn(name = "almacen_id")
	private AlmacenEntity almacen;
	
	@ManyToOne
	@JoinColumn(name = "producto_id")
	private ProductoEntity producto;
}
