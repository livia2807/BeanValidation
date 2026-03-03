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

import com.projetoUsandoValidation.entity.Medicamento;
import com.projetoUsandoValidation.service.MedicamentoService;

@RestController
@RequestMapping("/medicamento")
public class MedicamentoController {

	@Autowired
	private MedicamentoService medicamentoService;

	public MedicamentoController(MedicamentoService medicamentoService) {
		this.medicamentoService = medicamentoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Medicamento> buscarMedicamentoId(@PathVariable Long id) {
		Medicamento medicamento = medicamentoService.buscarMedicamentoId(id);
		if (medicamento != null) {
			return ResponseEntity.ok(medicamento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Medicamento>> buscarMedicamento() {
		List<Medicamento> medicamento = medicamentoService.buscarMedicamento();
		return ResponseEntity.ok(medicamento);
	}

	@PostMapping("/")
	public ResponseEntity<Medicamento> salvaMedicamento(@RequestBody Medicamento medicamento) {
		Medicamento medicamentoSalvo = medicamentoService.salvarMedicamento(medicamento);
		return ResponseEntity.status(HttpStatus.CREATED).body(medicamentoSalvo);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Medicamento> alteraMedicamento(@PathVariable Long id, @RequestBody Medicamento medicamento) {
		Medicamento medicamentoAtualizado = medicamentoService.atualizaMedicamento(id, medicamento);
		if (medicamentoAtualizado != null) {
			return ResponseEntity.ok(medicamentoAtualizado);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Medicamento> apagaMedicamento(@PathVariable Long id) {
		boolean apagou = medicamentoService.apagarMedicamento(id);
		if (apagou) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
