package com.bdo.incidencias.dto;

import java.time.LocalDateTime;

public class IncidenciaResponse {

    private Long id;
    private String titulo;
    private String descripcion;

    private Integer prioridadCodigo;
    private String prioridadDescripcion;

    private Integer estadoCodigo;
    private String estadoDescripcion;

    private LocalDateTime fechaCreacion;

    private Long usuarioAsignadoId;
    private String usuarioAsignadoNombre;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getPrioridadCodigo() {
        return prioridadCodigo;
    }

    public void setPrioridadCodigo(Integer prioridadCodigo) {
        this.prioridadCodigo = prioridadCodigo;
    }

    public String getPrioridadDescripcion() {
        return prioridadDescripcion;
    }

    public void setPrioridadDescripcion(String prioridadDescripcion) {
        this.prioridadDescripcion = prioridadDescripcion;
    }

    public Integer getEstadoCodigo() {
        return estadoCodigo;
    }

    public void setEstadoCodigo(Integer estadoCodigo) {
        this.estadoCodigo = estadoCodigo;
    }

    public String getEstadoDescripcion() {
        return estadoDescripcion;
    }

    public void setEstadoDescripcion(String estadoDescripcion) {
        this.estadoDescripcion = estadoDescripcion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public Long getUsuarioAsignadoId() {
        return usuarioAsignadoId;
    }

    public void setUsuarioAsignadoId(Long usuarioAsignadoId) {
        this.usuarioAsignadoId = usuarioAsignadoId;
    }

    public String getUsuarioAsignadoNombre() {
        return usuarioAsignadoNombre;
    }

    public void setUsuarioAsignadoNombre(String usuarioAsignadoNombre) {
        this.usuarioAsignadoNombre = usuarioAsignadoNombre;
    }
}