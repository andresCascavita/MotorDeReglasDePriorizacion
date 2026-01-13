package com.example.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.dto.SolicitudRequest;
import com.example.demo.dto.SolicitudResponse;
import com.example.demo.entity.Solicitud;
import com.example.demo.repository.SolicitudRepository;
import com.example.demo.service.priority.PriorityCalculator;

import jakarta.transaction.Transactional;

@Service
public class SolicitudService {
	
    private final SolicitudRepository solicitudRepository;
    private final PriorityCalculator priorityCalculator;
    
    public SolicitudService(SolicitudRepository solicitudRepository, 
                           PriorityCalculator priorityCalculator) {
        this.solicitudRepository = solicitudRepository;
        this.priorityCalculator = priorityCalculator;
    }
    
    @Transactional
    public Solicitud crearSolicitud(SolicitudRequest request) {
        Solicitud solicitud = new Solicitud();
        solicitud.setTipo(request.getTipo());
        solicitud.setPrioridadManual(request.getPrioridadManual());
        solicitud.setUsuario(request.getUsuario());
        
        return solicitudRepository.save(solicitud);
    }
    
    public List<SolicitudResponse> obtenerTodasSolicitudes() {
        List<Solicitud> solicitudes = solicitudRepository.findAll();
        solicitudes.forEach(solicitud -> 
        solicitud.setPrioridadCalculada(priorityCalculator.calcularPrioridad(solicitud))
    );
        return solicitudes.stream()
            .map(this::convertirAResponse)
            .collect(Collectors.toList());
    }
    
    public List<SolicitudResponse> obtenerSolicitudesOrdenadas() {
        List<Solicitud> solicitudes = solicitudRepository.findAll();
        
        // Calcular prioridad para cada solicitud
        solicitudes.forEach(solicitud -> 
            solicitud.setPrioridadCalculada(priorityCalculator.calcularPrioridad(solicitud))
        );
        
        // Ordenar por prioridad calculada (descendente - mayor prioridad primero)
        solicitudes.sort((s1, s2) -> 
            Double.compare(s2.getPrioridadCalculada(), s1.getPrioridadCalculada())
        );
        
        return solicitudes.stream()
            .map(this::convertirAResponse)
            .collect(Collectors.toList());
    }
    
    private SolicitudResponse convertirAResponse(Solicitud solicitud) {
        SolicitudResponse response = new SolicitudResponse();
        response.setId(solicitud.getId());
        response.setTipo(solicitud.getTipo());
        response.setPrioridadManual(solicitud.getPrioridadManual());
        response.setFechaCreacion(solicitud.getFechaCreacion());
        response.setUsuario(solicitud.getUsuario());
        response.setPrioridadCalculada(solicitud.getPrioridadCalculada());
        return response;
    }
}
