package com.bdo.incidencias.exception;

public class UsuarioNoEncontradoException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public UsuarioNoEncontradoException(Long id) {
        super("No existe ningún usuario con identificador: " + id);
    }
}