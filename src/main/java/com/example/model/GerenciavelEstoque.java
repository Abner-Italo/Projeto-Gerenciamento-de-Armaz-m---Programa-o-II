package com.example.model;

public interface GerenciavelEstoque {

    public void adicionarProduto(Produto produto);

    public void removerProduto(int id);

    public Produto buscarProduto(int id);

}
