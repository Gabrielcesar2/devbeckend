package br.unipar.backend.controleestoque.dao;

import br.unipar.backend.controleestoque.model.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException; // Adicione este import
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioDAO {

    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public Usuario gravar(Usuario usuario) {
        if (usuario.getId() == null) {
            entityManager.persist(usuario);
            return usuario;
        } else {
            return entityManager.merge(usuario);
        }
    }

    public UserDetails buscarPorLogin(String login) {
        return entityManager.createQuery(
                        "SELECT u FROM Usuario u WHERE u.username = :login", Usuario.class)
                .setParameter("login", login)
                .getSingleResult();
    }

    // Método para o serviço de registro
    public Usuario buscarPorUsername(String username) {
        try {
            return entityManager.createQuery(
                            "SELECT u FROM Usuario u WHERE u.username = :username", Usuario.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}