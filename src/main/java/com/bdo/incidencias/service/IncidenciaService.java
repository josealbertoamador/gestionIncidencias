package com.bdo.incidencias.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bdo.incidencias.exception.IncidenciaCerradaException;
import com.bdo.incidencias.exception.IncidenciaNoEncontradaException;
import com.bdo.incidencias.exception.UsuarioNoEncontradoException;
import com.bdo.incidencias.model.Incidencia;
import com.bdo.incidencias.model.Usuario;
import com.bdo.incidencias.model.enums.EstadoIncidencia;
import com.bdo.incidencias.model.enums.Prioridad;
import com.bdo.incidencias.repository.IncidenciaRepository;
import com.bdo.incidencias.repository.UsuarioRepository;


@Service
@Transactional
public class IncidenciaService {

    private final IncidenciaRepository incidenciaRepository;
    private final UsuarioRepository usuarioRepository;

    public IncidenciaService(
            IncidenciaRepository incidenciaRepository,
            UsuarioRepository usuarioRepository) {

        this.incidenciaRepository = incidenciaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Crea una incidencia con estado inicial ABIERTA.
     */
    public Incidencia crear(
            String titulo,
            String descripcion,
            Prioridad prioridad,
            Long usuarioAsignadoId) {

        Incidencia incidencia = new Incidencia();

        incidencia.setTitulo(titulo);
        incidencia.setDescripcion(descripcion);
        incidencia.setPrioridad(prioridad);
        incidencia.setEstado(EstadoIncidencia.ABIERTA);

        // La asignación de usuario es opcional.
        if (usuarioAsignadoId != null) {

            Usuario usuario = usuarioRepository.findById(usuarioAsignadoId)
                    .orElseThrow(() ->
                            new UsuarioNoEncontradoException(usuarioAsignadoId));

            incidencia.setUsuarioAsignado(usuario);
        }

        return incidenciaRepository.save(incidencia);
    }

    /**
     * Recupera todas las incidencias o filtra por estado.
     */
    @Transactional(readOnly = true)
    public List<Incidencia> listar(EstadoIncidencia estado) {

        if (estado == null) {
            return incidenciaRepository.findAll();
        }

        return incidenciaRepository.findByEstado(estado);
    }

    /**
     * Cambia el estado de una incidencia.
     * Una incidencia cerrada no puede volver a abrirse.
     */
    public Incidencia cambiarEstado(Long id, EstadoIncidencia nuevoEstado) {

        Incidencia incidencia = incidenciaRepository.findById(id)
                .orElseThrow(() -> new IncidenciaNoEncontradaException(id));

        if (incidencia.getEstado() == EstadoIncidencia.CERRADA
                && nuevoEstado != EstadoIncidencia.CERRADA) {

            throw new IncidenciaCerradaException(id);
        }

        incidencia.setEstado(nuevoEstado);

        return incidenciaRepository.save(incidencia);
    }
}