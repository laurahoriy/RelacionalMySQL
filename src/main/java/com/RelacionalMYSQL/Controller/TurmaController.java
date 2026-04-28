package com.RelacionalMYSQL.Controller;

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

import com.RelacionalMYSQL.Entity.Turma;
import com.RelacionalMYSQL.Service.TurmaService;

@RestController
@RequestMapping("/turma")
public class TurmaController {

	@Autowired
	private TurmaService usuarioService;

	public TurmaController(TurmaService usuarioService) {
		this.usuarioService = usuarioService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Turma> buscarUsuarioId(@PathVariable Long id) {
		Turma usuario = usuarioService.buscarUsuariosPorId(id);

		if (usuario != null) {
			return ResponseEntity.ok(usuario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Turma>> buscarTodosUsuarios() {
		List<Turma> usuarios = usuarioService.buscarTodosUsuarios();
		return ResponseEntity.ok(usuarios);
	}

	@PostMapping("/")
	public ResponseEntity<Turma> salvaProduto(@RequestBody Turma usuarios) {
		Turma saveUsuarios = usuarioService.salvarUsuario(usuarios);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveUsuarios);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Turma> alteraUsuarios(@PathVariable Long id, @RequestBody Turma usuarios) {
		Turma atualizaUsuarios = usuarioService.atualizarUsuario(id, usuarios);

		if (atualizaUsuarios != null) {
			return ResponseEntity.ok(atualizaUsuarios);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Turma> apagarUsuario(@PathVariable Long id) {
		boolean apagarUsuario = usuarioService.apagarUsuario(id);

		if (apagarUsuario) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}