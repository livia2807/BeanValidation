package com.projetoUsandoValidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoUsandoValidation.entity.Medicamento;
import com.projetoUsandoValidation.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

	private MedicamentoRepository medicamentoRepository;

	public MedicamentoService(MedicamentoRepository medicamentoRepository) {
		this.medicamentoRepository = medicamentoRepository;
	}

	public List<Medicamento> buscarMedicamento() {
		return medicamentoRepository.findAll();
	}

	public Medicamento buscarMedicamentoId(Long id) {
		Optional<Medicamento> medicamento = medicamentoRepository.findById(id);
		return medicamento.orElse(null);
	}

	public Medicamento salvarMedicamento(Medicamento medicamento) {
		return medicamentoRepository.save(medicamento);
	}

	public Medicamento atualizaMedicamento(Long id, Medicamento medicamento) {
		Optional<Medicamento> exeMedicamento = medicamentoRepository.findById(id);
		if (exeMedicamento.isPresent()) {
			medicamento.setId(id);
			return medicamentoRepository.save(medicamento);
		} else {
			return null;
		}
	}

	public Boolean apagarMedicamento(Long id) {
		Optional<Medicamento> delMedicamento = medicamentoRepository.findById(id);
		if (delMedicamento.isPresent()) {
			medicamentoRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
