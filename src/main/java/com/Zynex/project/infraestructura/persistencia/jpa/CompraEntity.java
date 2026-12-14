package com.Zynex.project.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "compra")
public class CompraEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private LocalDateTime fecha = LocalDateTime.now();
	private BigDecimal subtotal;
	private BigDecimal impuesto;
	private BigDecimal total;
	private String estado;
	private String observacion;

	@ManyToOne
	@JoinColumn(name = "proveedor_id")
	private ProveedorEntity proveedor;
}
