package br.unipar.backend.controleestoque.service;

import br.unipar.backend.controleestoque.dao.ProdutoDAO;
import br.unipar.backend.controleestoque.model.Produto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoDAO produtoDAO;

    public ProdutoService(ProdutoDAO produtoDAO) {
        this.produtoDAO = produtoDAO;
    }

    public Produto gravar(Produto produto) {
        return produtoDAO.gravar(produto);
    }

    public Produto buscarPorId(Long id) {
        return produtoDAO.buscarPorId(id);
    }

    public List<Produto> buscarTodos() {
        return produtoDAO.buscarTodos();
    }

    public void excluir(Long id) {
        produtoDAO.excluir(id);
    }
}