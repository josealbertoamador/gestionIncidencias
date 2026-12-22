package com.bdo.incidencias.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.bdo.incidencias.dto.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Incidencia inexistente: HTTP 404.
     */
    @ExceptionHandler(IncidenciaNoEncontradaException.class)
    public ResponseEntity<ErrorResponse> manejarIncidenciaNoEncontrada(
            IncidenciaNoEncontradaException ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request
        );
    }

    /**
     * Usuario inexistente: HTTP 404.
     */
    @ExceptionHandler(UsuarioNoEncontradoException.class)
    public ResponseEntity<ErrorResponse> manejarUsuarioNoEncontrado(
            UsuarioNoEncontradoException ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                request
        );
    }

    /**
     * Intento de reabrir una incidencia cerrada: HTTP 409.
     */
    @ExceptionHandler(IncidenciaCerradaException.class)
    public ResponseEntity<ErrorResponse> manejarIncidenciaCerrada(
            IncidenciaCerradaException ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                request
        );
    }

    /**
     * Errores de validación de los DTO: HTTP 400.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> manejarValidacion(
            MethodArgumentNotValidException ex,
            WebRequest request) {

        String mensaje = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::obtenerMensajeValidacion)
                .findFirst()
                .orElse("Los datos enviados no son válidos");

        return crearRespuesta(
                HttpStatus.BAD_REQUEST,
                mensaje,
                request
        );
    }

    /**
     * Códigos de prioridad o estado desconocidos: HTTP 400.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> manejarArgumentoNoValido(
            IllegalArgumentException ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                request
        );
    }

    /**
     * JSON mal formado o con tipos incompatibles: HTTP 400.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> manejarJsonNoValido(
            HttpMessageNotReadableException ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.BAD_REQUEST,
                "El cuerpo de la petición no contiene un JSON válido",
                request
        );
    }

    /**
     * Recurso o endpoint inexistente: HTTP 404.
     */
    @ExceptionHandler({
            NoHandlerFoundException.class,
            NoResourceFoundException.class
    })
    public ResponseEntity<ErrorResponse> manejarRecursoNoEncontrado(
            Exception ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.NOT_FOUND,
                "El recurso solicitado no existe",
                request
        );
    }
    
    /**
     * Parámetros de URL con tipos incorrectos: HTTP 400.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> manejarParametroNoValido(
            MethodArgumentTypeMismatchException ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.BAD_REQUEST,
                "El parámetro '" + ex.getName() + "' tiene un valor no válido",
                request
        );
    }

    /**
     * Cualquier otro error inesperado: HTTP 500.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> manejarErrorGeneral(
            Exception ex,
            WebRequest request) {

        return crearRespuesta(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Se ha producido un error interno en el servidor",
                request
        );
    }

    /**
     * Construye la respuesta de error común.
     */
    private ResponseEntity<ErrorResponse> crearRespuesta(
            HttpStatus estado,
            String mensaje,
            WebRequest request) {

        ErrorResponse respuesta = new ErrorResponse(
                LocalDateTime.now(),
                estado.value(),
                estado.getReasonPhrase(),
                mensaje,
                request.getDescription(false).replace("uri=", "")
        );

        return ResponseEntity.status(estado).body(respuesta);
    }

    private String obtenerMensajeValidacion(FieldError error) {
        return error.getDefaultMessage();
    }
}