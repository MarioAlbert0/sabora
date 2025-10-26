package com.cocinaartesanal.gestion_cocina.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cocinaartesanal.gestion_cocina.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
   
}
