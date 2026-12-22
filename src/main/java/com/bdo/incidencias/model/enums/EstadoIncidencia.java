package com.bdo.incidencias.model.enums;

public enum EstadoIncidencia {

    ABIERTA(1, "Incidencia abierta"),
    EN_CURSO(2, "Incidencia en curso"),
    CERRADA(3, "Incidencia cerrada");

    private final int codigo;
    private final String descripcion;

    EstadoIncidencia(int codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static EstadoIncidencia obtenerPorCodigo(int codigo) {
        for (EstadoIncidencia estado : values()) {
            if (estado.codigo == codigo) {
                return estado;
            }
        }

        throw new IllegalArgumentException(
            "Código de estado no válido: " + codigo
        );
    }
}