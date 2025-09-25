package com.example.javaspring_authorization_repository.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.javaspring_authorization_repository.exceptions.RecursoNaoEncontradoException;
import com.example.javaspring_authorization_repository.model.Produto;
import com.example.javaspring_authorization_repository.services.ProdutoServices;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {
    
    private final ProdutoServices produtoServices;

    public ProdutoController(ProdutoServices produtoServices){
        this.produtoServices = produtoServices;
    }

    @GetMapping // Não retornando nada, ele chama a lista por padrão
    public List<Produto> listarProdutos() {
        return produtoServices.listarProdutos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarProduto(@PathVariable Long id) {
            Produto produto = produtoServices.buscarPorId(id);
            return ResponseEntity.ok(produto);
    }
    
    @PostMapping
    public Produto criarProduto(@RequestBody Produto produto) {
        return produtoServices.salvarProduto(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        produtoServices.deletarProduto(id);
        return ResponseEntity.noContent().build();
    }
    
    
    
}
