package com.example.javaspring_authorization_repository.services;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.javaspring_authorization_repository.exceptions.RecursoNaoEncontradoException;
import com.example.javaspring_authorization_repository.model.Produto;
import com.example.javaspring_authorization_repository.repository.ProdutoRepository;

@Service
public class ProdutoServices {
    private final ProdutoRepository produtoRepository;

    public ProdutoServices(ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    public List<Produto> listarProdutos(){
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id){
        return produtoRepository.findById(id)
            .orElseThrow(() -> new RecursoNaoEncontradoException("Produto com id "+id+" não encontrado."));
    } 

    public Produto salvarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public void deletarProduto(Long id){

        if(!produtoRepository.existsById(id)){
            throw new RecursoNaoEncontradoException("Produto com id "+id+" não encontrado");
        }
        produtoRepository.deleteById(id);
    }
}
