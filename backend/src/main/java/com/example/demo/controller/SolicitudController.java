package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.SolicitudRequest;
import com.example.demo.dto.SolicitudResponse;
import com.example.demo.entity.Solicitud;
import com.example.demo.service.SolicitudService;
import com.example.demo.service.priority.DefaultPriorityCalculator;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/solicitudes/")
@CrossOrigin(origins = "http://localhost:3000/")  // ← Asegúrate de tener 
public class SolicitudController {

	private final SolicitudService solicitudService;

	public SolicitudController(SolicitudService solicitudService) {
		this.solicitudService = solicitudService;
	}

	@PostMapping
	public ResponseEntity<SolicitudResponse> crearSolicitud(@Valid @RequestBody SolicitudRequest request) {

		var solicitud = solicitudService.crearSolicitud(request);
		var response = convertirAResponse(solicitud);
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@GetMapping
	public ResponseEntity<List<SolicitudResponse>> obtenerTodas() {
		List<SolicitudResponse> solicitudes = solicitudService.obtenerTodasSolicitudes();
		return ResponseEntity.ok(solicitudes);
	}

	@GetMapping("/ordenadas")
	public ResponseEntity<List<SolicitudResponse>> obtenerOrdenadas() {
		List<SolicitudResponse> solicitudes = solicitudService.obtenerSolicitudesOrdenadas();
		return ResponseEntity.ok(solicitudes);
	}

	private SolicitudResponse convertirAResponse(Solicitud solicitud) {
		SolicitudResponse response = new SolicitudResponse();
		response.setId(solicitud.getId());
		response.setTipo(solicitud.getTipo());
		response.setPrioridadManual(solicitud.getPrioridadManual());
		response.setFechaCreacion(solicitud.getFechaCreacion());
		response.setUsuario(solicitud.getUsuario());

		// Calcular prioridad para esta sola solicitud
		var calculator = new DefaultPriorityCalculator();
		response.setPrioridadCalculada(calculator.calcularPrioridad(solicitud));

		return response;
	}
}
