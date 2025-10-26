package com.cocinaartesanal.gestion_cocina.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cocinaartesanal.gestion_cocina.model.Empleado;
import com.cocinaartesanal.gestion_cocina.model.Fichaje;
import com.cocinaartesanal.gestion_cocina.repository.EmpleadoRepository;
import com.cocinaartesanal.gestion_cocina.service.NominaService;

@RestController
@RequestMapping("/api/personal") 
public class PersonalController {

    private final EmpleadoRepository empleadoRepository;
    private final NominaService nominaService;

    public PersonalController(EmpleadoRepository empleadoRepository, NominaService nominaService) {
        this.empleadoRepository = empleadoRepository;
        this.nominaService = nominaService;
    }

    // ---  Empleados ---
    @PostMapping("/empleados")
    public Empleado crearEmpleado(@RequestBody Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    @GetMapping("/empleados")
    public List<Empleado> obtenerEmpleados() {
        return empleadoRepository.findAll();
    }

    // --- Fichajes ---
    @PostMapping("/empleados/{id}/entrada")
    public Fichaje ficharEntrada(@PathVariable Long id) {
        return nominaService.registrarEntrada(id);
    }

    @PostMapping("/empleados/{id}/salida")
    public Fichaje ficharSalida(@PathVariable Long id) {
        return nominaService.registrarSalida(id);
    }

    // --- Nomina ---
    @GetMapping("/empleados/{id}/nomina")
    public ResponseEntity<?> calcularNomina(
            @PathVariable Long id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fechaFin) {
        
        double totalAPagar = nominaService.calcularPago(id, fechaInicio, fechaFin);
        // JSON  con el resultado
        return ResponseEntity.ok(Map.of("totalAPagar", totalAPagar));
    }
}

