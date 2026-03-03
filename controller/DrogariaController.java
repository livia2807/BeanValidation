package com.projetoUsandoValidation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetoUsandoValidation.entity.Drogaria;
import com.projetoUsandoValidation.service.DrogariaService;

@RestController
@RequestMapping("/drogaria")
public class DrogariaController {

	@Autowired
	private DrogariaService drogariaService;

	public DrogariaController(DrogariaService drogariaService) {
		this.drogariaService = drogariaService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Drogaria> buscarDrogariaId(@PathVariable Long id) {
		Drogaria drogaria = drogariaService.buscarDrogariaId(id);
		if (drogaria != null) {
			return ResponseEntity.ok(drogaria);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Drogaria>> buscarDrogaria() {
		List<Drogaria> drogaria = drogariaService.buscarDrogaria();
		return ResponseEntity.ok(drogaria);
	}

	@PostMapping("/")
	public ResponseEntity<Drogaria> salvaDrogaria(@RequestBody Drogaria drogaria) {
		Drogaria drogariaSalva = drogariaService.salvarDrogaria(drogaria);
		return ResponseEntity.status(HttpStatus.CREATED).body(drogariaSalva);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Drogaria> alteraDrogaria(@PathVariable Long id, @RequestBody Drogaria drogaria) {
		Drogaria drogariaAtualizada = drogariaService.atualizaDrogaria(id, drogaria);
		if (drogariaAtualizada != null) {
			return ResponseEntity.ok(drogariaAtualizada);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Drogaria> apagaDrogaria(@PathVariable Long id) {
		boolean apagou = drogariaService.apagarDrogaria(id);
		if (apagou) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
