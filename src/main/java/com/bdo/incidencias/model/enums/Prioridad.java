package com.bdo.incidencias.model.enums;

public enum Prioridad {

    BAJA(1, "Prioridad baja"),
    MEDIA(2, "Prioridad media"),
    ALTA(3, "Prioridad alta");

    private final int codigo;
    private final String descripcion;

    Prioridad(int codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static Prioridad obtenerPorCodigo(int codigo) {
        for (Prioridad prioridad : values()) {
            if (prioridad.codigo == codigo) {
                return prioridad;
            }
        }

        throw new IllegalArgumentException(
            "Código de prioridad no válido: " + codigo
        );
    }
}