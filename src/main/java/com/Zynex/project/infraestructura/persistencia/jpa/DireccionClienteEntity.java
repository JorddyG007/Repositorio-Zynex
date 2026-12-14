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
@Table(name = "direccion_cliente")
public class DireccionClienteEntity implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	private String callePrincipal;
	private String calleSecundaria;
	private String referencia;
	private String ciudad;
	private String provincia;
	private boolean esPrincipal;

	@ManyToOne
	@JoinColumn(name = "cliente_id")
	private ClienteEntity cliente;
}
