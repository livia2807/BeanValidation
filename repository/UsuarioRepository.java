package com.projetoUsandoValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoUsandoValidation.entity.Usuario;

public interface UsuarioRepository extends JpaRepository <Usuario, Long>{

}
