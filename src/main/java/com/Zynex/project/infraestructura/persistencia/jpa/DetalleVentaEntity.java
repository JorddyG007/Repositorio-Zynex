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
@Table(name = "detalle_venta")
public class DetalleVentaEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private int cantidad;
	private BigDecimal precioUnitario;
	private BigDecimal descuento;
	private BigDecimal subtotal;

	@ManyToOne
	@JoinColumn(name = "venta_id")
	private VentaEntity venta;
	
	@ManyToOne
	@JoinColumn(name = "producto_id")
	private ProductoEntity producto;
}
