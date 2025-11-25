package br.unipar.backend.controleestoque.service;

import br.unipar.backend.controleestoque.dao.UsuarioDAO;
import br.unipar.backend.controleestoque.dto.DadosAutenticacaoDTO;
import br.unipar.backend.controleestoque.model.Usuario;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService implements UserDetailsService {

    private final UsuarioDAO usuarioDAO;
    private final PasswordEncoder passwordEncoder; // 🚨 NOVO CAMPO

    // Construtor atualizado para injetar PasswordEncoder
    public UsuarioService(UsuarioDAO usuarioDAO, PasswordEncoder passwordEncoder) {
        this.usuarioDAO = usuarioDAO;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        try {
            // Este método usa buscarPorLogin(String), que será ajustado abaixo no DAO
            return usuarioDAO.buscarPorLogin(login);
        } catch (Exception e) {
            throw new UsernameNotFoundException("Usuário não encontrado: " + login);
        }
    }

    public Usuario gravar(Usuario usuario) {
        return usuarioDAO.gravar(usuario);
    }

    // 🔑 MÉTODO DE VERIFICAÇÃO DE EXISTÊNCIA (Para o RegistroController)
    public boolean existsByUsername(String username) {
        return usuarioDAO.buscarPorUsername(username) != null;
    }

    // 🔑 MÉTODO DE REGISTRO COM CRIPTOGRAFIA
    public Usuario registrarNovoUsuario(DadosAutenticacaoDTO dados) {
        Usuario novoUsuario = new Usuario();

        novoUsuario.setUsername(dados.username());

        // CRIPTOGRAFIA DA SENHA ANTES DE SALVAR:
        String senhaCriptografada = passwordEncoder.encode(dados.password());
        novoUsuario.setPassword(senhaCriptografada);

        return usuarioDAO.gravar(novoUsuario);
    }
}