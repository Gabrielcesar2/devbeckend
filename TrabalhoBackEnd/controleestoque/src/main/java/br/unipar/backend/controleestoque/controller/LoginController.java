package br.unipar.backend.controleestoque.controller;

import br.unipar.backend.controleestoque.dto.DadosAutenticacaoDTO;
import br.unipar.backend.controleestoque.model.Usuario;
import br.unipar.backend.controleestoque.security.TokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public LoginController(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    @PostMapping
    public String login(@RequestBody @Valid DadosAutenticacaoDTO dados) {
        // Cria o objeto de autenticação com as credenciais
        UsernamePasswordAuthenticationToken tokenLogin =
                new UsernamePasswordAuthenticationToken(dados.username(), dados.password());

        // Autentica o usuário
        Authentication authentication = authenticationManager.authenticate(tokenLogin);

        // Gera o token JWT para o usuário autenticado
        return tokenService.gerarToken((Usuario) authentication.getPrincipal());
    }
}
