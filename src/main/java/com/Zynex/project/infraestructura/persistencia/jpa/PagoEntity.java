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
@Table(name = "pago")
public class PagoEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private LocalDateTime fecha = LocalDateTime.now();
	private BigDecimal monto;
	private String referencia;
	private String estado;

	@ManyToOne
	@JoinColumn(name = "venta_id")
	private VentaEntity venta;

	@ManyToOne
	@JoinColumn(name = "metodo_pago_id")
	private MetodoPagoEntity metodoPago;
}
