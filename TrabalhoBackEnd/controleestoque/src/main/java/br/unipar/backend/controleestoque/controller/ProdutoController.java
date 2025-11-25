package br.unipar.backend.controleestoque.controller;

import br.unipar.backend.controleestoque.model.Produto;
import br.unipar.backend.controleestoque.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @PostMapping
    public ResponseEntity<Produto> gravar(@RequestBody Produto produto) {
        try {
            Produto produtoGravado = produtoService.gravar(produto);
            return new ResponseEntity<>(produtoGravado, HttpStatus.CREATED);
        } catch (Exception e) {
            // Retorna um ResponseEntity com status 400 (Bad Request) e corpo null
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<Produto>> buscarTodos() {
        return new ResponseEntity<>(produtoService.buscarTodos(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        Produto produto = produtoService.buscarPorId(id);

        if (produto != null) {
            // Retorno OK: usa ResponseEntity.ok().body(produto)
            return ResponseEntity.ok().body(produto);
        }

        // Retorno NOT FOUND: usa ResponseEntity.notFound().build()
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        try {
            produtoService.excluir(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}