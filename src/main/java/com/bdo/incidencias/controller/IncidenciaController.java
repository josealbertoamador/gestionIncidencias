package com.bdo.incidencias.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bdo.incidencias.dto.CambiarEstadoRequest;
import com.bdo.incidencias.dto.IncidenciaRequest;
import com.bdo.incidencias.dto.IncidenciaResponse;
import com.bdo.incidencias.model.Incidencia;
import com.bdo.incidencias.model.Usuario;
import com.bdo.incidencias.model.enums.EstadoIncidencia;
import com.bdo.incidencias.model.enums.Prioridad;
import com.bdo.incidencias.service.IncidenciaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/incidencias")
public class IncidenciaController {

    private final IncidenciaService incidenciaService;

    public IncidenciaController(IncidenciaService incidenciaService) {
        this.incidenciaService = incidenciaService;
    }

    /**
     * Crea una incidencia.
     */
    @PostMapping
    public ResponseEntity<IncidenciaResponse> crear(
            @Valid @RequestBody IncidenciaRequest request) {

        Prioridad prioridad = Prioridad.obtenerPorCodigo(
                request.getPrioridad());

        Incidencia incidencia = incidenciaService.crear(
                request.getTitulo(),
                request.getDescripcion(),
                prioridad,
                request.getUsuarioAsignadoId()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertirRespuesta(incidencia));
    }

    /**
     * Lista todas las incidencias o filtra por estado.
     *
     * Ejemplo: GET /api/incidencias?estado=1
     */
    @GetMapping
    public ResponseEntity<List<IncidenciaResponse>> listar(
            @RequestParam(required = false) Integer estado) {

        EstadoIncidencia estadoIncidencia = null;

        if (estado != null) {
            estadoIncidencia = EstadoIncidencia.obtenerPorCodigo(estado);
        }

        List<IncidenciaResponse> respuesta = incidenciaService
                .listar(estadoIncidencia)
                .stream()
                .map(this::convertirRespuesta)
                .toList();

        return ResponseEntity.ok(respuesta);
    }

    /**
     * Cambia el estado de una incidencia.
     */
    @PatchMapping("/{id}/estado")
    public ResponseEntity<IncidenciaResponse> cambiarEstado(
            @PathVariable Long id,
            @Valid @RequestBody CambiarEstadoRequest request) {

        EstadoIncidencia nuevoEstado = EstadoIncidencia.obtenerPorCodigo(
                request.getEstado());

        Incidencia incidencia = incidenciaService.cambiarEstado(
                id,
                nuevoEstado
        );

        return ResponseEntity.ok(convertirRespuesta(incidencia));
    }

    /**
     * Convierte una entidad Incidencia en su DTO de respuesta.
     */
    private IncidenciaResponse convertirRespuesta(Incidencia incidencia) {

        IncidenciaResponse respuesta = new IncidenciaResponse();

        respuesta.setId(incidencia.getId());
        respuesta.setTitulo(incidencia.getTitulo());
        respuesta.setDescripcion(incidencia.getDescripcion());

        respuesta.setPrioridadCodigo(
                incidencia.getPrioridad().getCodigo());

        respuesta.setPrioridadDescripcion(
                incidencia.getPrioridad().getDescripcion());

        respuesta.setEstadoCodigo(
                incidencia.getEstado().getCodigo());

        respuesta.setEstadoDescripcion(
                incidencia.getEstado().getDescripcion());

        respuesta.setFechaCreacion(incidencia.getFechaCreacion());

        Usuario usuario = incidencia.getUsuarioAsignado();

        if (usuario != null) {
            respuesta.setUsuarioAsignadoId(usuario.getId());
            respuesta.setUsuarioAsignadoNombre(usuario.getNombre());
        }

        return respuesta;
    }
}