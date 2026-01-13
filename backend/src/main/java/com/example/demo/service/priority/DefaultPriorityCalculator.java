package com.example.demo.service.priority;

import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.example.demo.entity.Solicitud;
import com.example.demo.entity.TipoSolicitud;

@Component
public class DefaultPriorityCalculator implements PriorityCalculator {
    
    // Factores configurables
    private static final double FACTOR_INCIDENTE = 3.0;
    private static final double FACTOR_REQUERIMIENTO = 1.5;
    private static final double FACTOR_CONSULTA = 1.0;
    
    // NUEVO: Configuración más granular
    private static final double FACTOR_ANTIGUEDAD_POR_MINUTO = 0.02; 
    private static final int INTERVALO_MINUTOS = 5; 
    
    @Override
    public double calcularPrioridad(Solicitud solicitud) {
        double prioridadBase = solicitud.getPrioridadManual();
        
        double factorTipo = getFactorPorTipo(solicitud.getTipo());
        double factorAntiguedad = calcularFactorAntiguedad(solicitud.getFechaCreacion());
        
        return prioridadBase * factorTipo * factorAntiguedad;
    }
    
    private double getFactorPorTipo(TipoSolicitud tipo) {
        return switch(tipo) {
            case INCIDENTE -> FACTOR_INCIDENTE;
            case REQUERIMIENTO -> FACTOR_REQUERIMIENTO;
            case CONSULTA -> FACTOR_CONSULTA;
            default -> 1.0;
        };
    }
    
    private double calcularFactorAntiguedad(LocalDateTime fechaCreacion) {
        long minutosDesdeCreacion = Duration.between(fechaCreacion, LocalDateTime.now()).toMinutes();
        
        long intervalosTranscurridos = minutosDesdeCreacion / INTERVALO_MINUTOS;
        
        return 1.0 + (intervalosTranscurridos * FACTOR_ANTIGUEDAD_POR_MINUTO);
    }
}