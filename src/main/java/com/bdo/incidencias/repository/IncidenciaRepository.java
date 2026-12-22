package com.bdo.incidencias.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bdo.incidencias.model.Incidencia;
import com.bdo.incidencias.model.enums.EstadoIncidencia;

public interface IncidenciaRepository extends JpaRepository<Incidencia, Long> {

    @Override
    @EntityGraph(attributePaths = "usuarioAsignado")
    List<Incidencia> findAll();

    @EntityGraph(attributePaths = "usuarioAsignado")
    List<Incidencia> findByEstado(EstadoIncidencia estado);
    
    @Override
    @EntityGraph(attributePaths = "usuarioAsignado")
    Optional<Incidencia> findById(Long id);
}
