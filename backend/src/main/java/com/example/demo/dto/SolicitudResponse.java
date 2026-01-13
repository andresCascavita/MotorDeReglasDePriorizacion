package com.example.demo.dto;

import java.time.LocalDateTime;

import com.example.demo.entity.TipoSolicitud;

public class SolicitudResponse {

	private Long id;
	
	private TipoSolicitud tipo;
	
	private Integer prioridadManual;
	
	private LocalDateTime fechaCreacion;
	
	private String usuario;

	private Double prioridadCalculada;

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
