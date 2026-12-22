package com.bdo.incidencias.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.bdo.incidencias.exception.IncidenciaCerradaException;
import com.bdo.incidencias.model.Incidencia;
import com.bdo.incidencias.model.enums.EstadoIncidencia;
import com.bdo.incidencias.model.enums.Prioridad;
import com.bdo.incidencias.repository.IncidenciaRepository;
import com.bdo.incidencias.repository.UsuarioRepository;


@ExtendWith(MockitoExtension.class)
class IncidenciaServiceTest {

    @Mock
    private IncidenciaRepository incidenciaRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private IncidenciaService incidenciaService;

    private Incidencia incidencia;

    @BeforeEach
    void setUp() {
        incidencia = new Incidencia();
    }

    /**
     * Comprueba que una incidencia nueva se crea siempre con estado ABIERTA.
     */
    @Test
    void crearIncidenciaDebeEstarAbiertaInicialmente() {

        when(incidenciaRepository.save(any(Incidencia.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Incidencia resultado = incidenciaService.crear(
                "Error de conexión",
                "No funciona la conexión VPN",
                Prioridad.ALTA,
                null
        );

        assertEquals(EstadoIncidencia.ABIERTA, resultado.getEstado());
        assertEquals("Error de conexión", resultado.getTitulo());
        assertEquals(Prioridad.ALTA, resultado.getPrioridad());

        verify(incidenciaRepository).save(any(Incidencia.class));
    }

    /**
     * Comprueba que una incidencia cerrada no puede volver a abrirse.
     */
    @Test
    void cambiarEstadoDeIncidenciaCerradaDebeLanzarExcepcion() {

        incidencia.setEstado(EstadoIncidencia.CERRADA);

        when(incidenciaRepository.findById(1L))
                .thenReturn(Optional.of(incidencia));

        assertThrows(
                IncidenciaCerradaException.class,
                () -> incidenciaService.cambiarEstado(
                        1L,
                        EstadoIncidencia.ABIERTA
                )
        );

        verify(incidenciaRepository, never())
                .save(any(Incidencia.class));
    }
}