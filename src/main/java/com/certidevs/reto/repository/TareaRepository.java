package com.certidevs.reto.repository;

import com.certidevs.reto.entity.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {

    List<Tarea> findByTitulo(String titulo);

    long countByCompletadaFalse();

    @Query("SELECT t FROM Tarea t WHERE t.proyecto.id = :proyectoId")
    List<Tarea> findAllByProyectoId(@Param("proyectoId") Long proyectoId);
}
