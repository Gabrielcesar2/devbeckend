package br.unipar.backend.controleestoque.service;

import br.unipar.backend.controleestoque.dao.UsuarioDAO;
import br.unipar.backend.controleestoque.model.Usuario;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class InicializacaoApplication implements CommandLineRunner {

    private final UsuarioDAO usuarioDAO;

    public InicializacaoApplication(UsuarioDAO usuarioDAO) {
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public void run(String... args) throws Exception {
        // Verifica se já existe um usuário padrão ('admin')
        try {
            // AQUI TAMBÉM DEPENDE DO DAO CORRIGIDO.
            usuarioDAO.buscarPorLogin("admin");
            System.out.println("Usuário 'admin' já existe.");

        } catch (Exception e) {
            // Se o usuário não foi encontrado (exceção), ele é criado
            Usuario usuarioAdmin = new Usuario();
            usuarioAdmin.setUsername("admin");

            // 🔑 ESTE É O PASSO CRÍTICO: CRIPTOGRAFAR ANTES DE SALVAR
            String senhaCriptografada = new BCryptPasswordEncoder().encode("123456");
            usuarioAdmin.setPassword(senhaCriptografada);
            usuarioAdmin.setRole("ADMIN");

            usuarioDAO.gravar(usuarioAdmin);
            System.out.println("Usuário 'admin' criado com sucesso.");
        }
    }
}