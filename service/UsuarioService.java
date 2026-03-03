package com.projetoUsandoValidation.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import com.projetoUsandoValidation.entity.Usuario;
import com.projetoUsandoValidation.repository.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository usuarioRepository;

	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public List<Usuario> buscarUsuario() {
		return usuarioRepository.findAll(); // Lista todos os aposentos
	}

	public Usuario buscarUsuarioId(Long id) {
		Optional<Usuario> usuario = usuarioRepository.findById(id);
		return usuario.orElse(null); // Busca aposento por ID ou retorna null se não existir
	}

	public Usuario salvarUsuario(Usuario usuario) {
		return usuarioRepository.save(usuario);// Salva ou atualiza o aposento
	}

	public Usuario atualizarUsuario(Long id, Usuario usuario) {
		Optional<Usuario> exeUsuario = usuarioRepository.findById(id);
		if (exeUsuario.isPresent()) {
			usuario.setId(id);
			return usuarioRepository.save(usuario);
		} else {
			return null;
		}
	}

	public Boolean apagarUsuario(Long id) {
		Optional<Usuario> delUsuario = usuarioRepository.findById(id);
		if (delUsuario.isPresent()) {
			usuarioRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
