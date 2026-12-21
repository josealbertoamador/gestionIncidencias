package com.bdo.incidencias.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bdo.incidencias.model.Incidencia;
import com.bdo.incidencias.model.enums.EstadoIncidencia;

public interface IncidenciaRepository extends JpaRepository<Incidencia, Long> {

    List<Incidencia> findByEstado(EstadoIncidencia estado);

}
