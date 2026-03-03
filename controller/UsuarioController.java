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

import com.projetoUsandoValidation.entity.Usuario;
import com.projetoUsandoValidation.service.UsuarioService;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

	@Autowired
	private UsuarioService usuarioService; // Declara uma variável para acessar o service e usar seus métodos para
											// manipular aposentos no banco de dados.

	public UsuarioController(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Usuario> buscarUsuarioId(@PathVariable Long id) {
		Usuario usuario = usuarioService.buscarUsuarioId(id);
		if (usuario != null) {
			return ResponseEntity.ok(usuario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Usuario>> buscarUsuarios() {
		List<Usuario> usuarios = usuarioService.buscarUsuario();
		return ResponseEntity.ok(usuarios);
	}

	@PostMapping("/")
	public ResponseEntity<Usuario> salvaUsuario(@RequestBody Usuario usuario) {
		Usuario usuarioSalvo = usuarioService.salvarUsuario(usuario);
		return ResponseEntity.status(HttpStatus.CREATED).body(usuarioSalvo);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Usuario> alteraUsuario(@PathVariable Long id, @RequestBody Usuario usuario) {
		Usuario usuarioAtualizado = usuarioService.atualizarUsuario(id, usuario);
		if (usuarioAtualizado != null) {
			return ResponseEntity.ok(usuarioAtualizado);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Usuario> apagaUsuario(@PathVariable Long id) {
		boolean apagou = usuarioService.apagarUsuario(id);
		if (apagou) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}