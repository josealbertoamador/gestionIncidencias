package com.bdo.incidencias.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bdo.incidencias.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
