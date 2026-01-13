package com.example.demo.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

@Entity
@Table(name = "solicitudes")
public class Solicitud {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private TipoSolicitud tipo;

	@Min(1)
	@Max(5)
	@Column(nullable = false)
	private Integer prioridadManual;

	@Column(nullable = false)
	private LocalDateTime fechaCreacion;

	@Column(nullable = false)
	private String usuario;

	@Transient
	private Double prioridadCalculada;

	// Constructores
	public Solicitud() {
		this.fechaCreacion = LocalDateTime.now();
	}

	public Solicitud(TipoSolicitud tipo, Integer prioridadManual, String usuario) {
		this();
		this.tipo = tipo;
		this.prioridadManual = prioridadManual;
		this.usuario = usuario;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public TipoSolicitud getTipo() {
		return tipo;
	}

	public void setTipo(TipoSolicitud tipo) {
		this.tipo = tipo;
	}

	public Integer getPrioridadManual() {
		return prioridadManual;
	}

	public void setPrioridadManual(Integer prioridadManual) {
		this.prioridadManual = prioridadManual;
	}

	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public Double getPrioridadCalculada() {
		return prioridadCalculada;
	}

	public void setPrioridadCalculada(Double prioridadCalculada) {
		this.prioridadCalculada = prioridadCalculada;
	}

}
