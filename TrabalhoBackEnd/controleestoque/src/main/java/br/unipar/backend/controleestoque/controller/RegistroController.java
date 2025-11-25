package br.unipar.backend.controleestoque.controller;

import br.unipar.backend.controleestoque.dto.DadosAutenticacaoDTO;
import br.unipar.backend.controleestoque.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class RegistroController {

    private final UsuarioService usuarioService;

    public RegistroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Endpoint para registrar um novo usuário no sistema.
     */
    @PostMapping("/register")
    public ResponseEntity<?> registrar(@RequestBody @Valid DadosAutenticacaoDTO dados) {
        // Verifica se o usuário já existe
        if (usuarioService.existsByUsername(dados.username())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Nome de usuário já está em uso!");
        }

        // A criptografia e o salvamento ocorrem no serviço.
        usuarioService.registrarNovoUsuario(dados);

        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário registrado com sucesso!");
    }
}