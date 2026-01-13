package com.example.demo.dto;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.demo.entity.TipoSolicitud;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class SolicitudRequest {

	@NotNull
	private TipoSolicitud tipo;

	@Min(value = 1, message = "La prioridad debe ser entre 1 y 5")
	@Max(value = 5, message = "La prioridad debe ser entre 1 y 5")
	@NotNull
	private Integer prioridadManual;

	@NotBlank(message = "El usuario es obligatorio")
	private String usuario;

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

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

}
