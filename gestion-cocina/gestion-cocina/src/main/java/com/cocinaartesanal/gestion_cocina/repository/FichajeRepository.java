package com.cocinaartesanal.gestion_cocina.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cocinaartesanal.gestion_cocina.model.Fichaje;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface FichajeRepository extends JpaRepository<Fichaje, Long> {

    Optional<Fichaje> findTopByEmpleadoIdAndHoraSalidaIsNullOrderByHoraEntradaDesc(Long empleadoId);
    List<Fichaje> findByEmpleadoIdAndHoraEntradaBetween(Long empleadoId, LocalDateTime inicio, LocalDateTime fin);

}



//en esta prestaña agregue los metodos para registrar la hora de entrada y salida, cuando realixe ambas por ende se va generando la nomina