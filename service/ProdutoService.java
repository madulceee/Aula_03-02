package com.projetojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetojpa.entity.Produto;
import com.projetojpa.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produto_repository;

    @Autowired
    public ProdutoService(ProdutoRepository produto_repository) {
        this.produto_repository = produto_repository;
    }

    public Produto saveProduto(Produto produto) {
        return produto_repository.save(produto);
    }

    public Produto getProdutoById(Long id) {
        return produto_repository.findById(id).orElse(null);
    }

    public List<Produto> getAllProdutos() {
        return produto_repository.findAll();
    }

    public void deleteProduto(Long id) {
        produto_repository.deleteById(id);
    }
}
