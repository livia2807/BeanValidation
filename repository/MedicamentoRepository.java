package com.projetoUsandoValidation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoUsandoValidation.entity.Medicamento;

public interface MedicamentoRepository extends JpaRepository <Medicamento, Long> {

}
