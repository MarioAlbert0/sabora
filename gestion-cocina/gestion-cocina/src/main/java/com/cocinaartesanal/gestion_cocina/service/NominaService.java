package com.cocinaartesanal.gestion_cocina.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.cocinaartesanal.gestion_cocina.model.Empleado;
import com.cocinaartesanal.gestion_cocina.model.Fichaje;
import com.cocinaartesanal.gestion_cocina.repository.EmpleadoRepository;
import com.cocinaartesanal.gestion_cocina.repository.FichajeRepository;

@Service
public class NominaService {

    private final FichajeRepository fichajeRepository;
    private final EmpleadoRepository empleadoRepository;

    public NominaService(FichajeRepository fichajeRepository, EmpleadoRepository empleadoRepository) {
        this.fichajeRepository = fichajeRepository;
        this.empleadoRepository = empleadoRepository;
    }

    // Inicia la jornada de un empleado
    public Fichaje registrarEntrada(Long empleadoId) {
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
        
        Fichaje nuevoFichaje = new Fichaje();
        nuevoFichaje.setEmpleado(empleado);
        nuevoFichaje.setHoraEntrada(LocalDateTime.now());
        return fichajeRepository.save(nuevoFichaje);
    }

    // Finaliza la jornada de un empleado
    public Fichaje registrarSalida(Long empleadoId) {
        Fichaje fichajeActivo = fichajeRepository.findTopByEmpleadoIdAndHoraSalidaIsNullOrderByHoraEntradaDesc(empleadoId)
                .orElseThrow(() -> new RuntimeException("No se encontró un fichaje de entrada activo para este empleado"));
        
        fichajeActivo.setHoraSalida(LocalDateTime.now());
        return fichajeRepository.save(fichajeActivo);
    }

    // calcular el pago
    public double calcularPago(Long empleadoId, LocalDateTime inicio, LocalDateTime fin) {
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        List<Fichaje> fichajesEnPeriodo = fichajeRepository.findByEmpleadoIdAndHoraEntradaBetween(empleadoId, inicio, fin);
        
        double totalHoras = 0;
        for (Fichaje fichaje : fichajesEnPeriodo) {
            if (fichaje.getHoraSalida() != null) {
                Duration duracion = Duration.between(fichaje.getHoraEntrada(), fichaje.getHoraSalida());
                totalHoras += duracion.toMinutes() / 60.0;
            }
        }
        return totalHoras * empleado.getTarifaPorHora();
    }
}
