package com.projetoUsandoValidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoUsandoValidation.entity.Drogaria;
import com.projetoUsandoValidation.repository.DrogariaRepository;

@Service
public class DrogariaService {

	private DrogariaRepository drogariaRepository;

	public DrogariaService(DrogariaRepository drogariaRepository) {
		this.drogariaRepository = drogariaRepository;
	}

	public List<Drogaria> buscarDrogaria() {
		return drogariaRepository.findAll();
	}

	public Drogaria buscarDrogariaId(Long id) {
		Optional<Drogaria> drogaria = drogariaRepository.findById(id);
		return drogaria.orElse(null);
	}

	public Drogaria salvarDrogaria(Drogaria drogaria) {
		return drogariaRepository.save(drogaria);
	}

	public Drogaria atualizaDrogaria(Long id, Drogaria drogaria) {
		Optional<Drogaria> exeDrogaria = drogariaRepository.findById(id);
		if (exeDrogaria.isPresent()) {
			drogaria.setId(id);
			return drogariaRepository.save(drogaria);
		} else {
			return null;
		}
	}

	public Boolean apagarDrogaria(Long id) {
		Optional<Drogaria> delDrogaria = drogariaRepository.findById(id);
		if (delDrogaria.isPresent()) {
			drogariaRepository.deleteById(id);
			return true;
		} else {
			return false;
		}
	}

}
