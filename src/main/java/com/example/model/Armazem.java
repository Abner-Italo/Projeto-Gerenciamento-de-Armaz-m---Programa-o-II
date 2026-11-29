package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class Armazem implements GerenciavelEstoque{
    private Endereco endereco;
    private String nome;
    private int capacidadeArmazenamento;
    private List<Produto> produtosEstocados;

    //construtor padrão
    public Armazem(){
        System.out.println("Sem endereço");
        setNome("A definir");
        setCapacidadeArmazenamento(0);

        produtosEstocados = new ArrayList<>();
    }

    //construtor parametrizado
    public Armazem(Endereco endereco, String nome, int capacidadeArmazenamento){
        setEndereco(endereco);
        setNome(nome);
        setCapacidadeArmazenamento(capacidadeArmazenamento);
        System.out.println("Armazem criado!");

        produtosEstocados = new ArrayList<>();
    }


    @Override 
    public void adicionarProduto(Produto produto){
        if(produtosEstocados.size() <= getCapacidadeArmazenamento()){
            produtosEstocados.add(produto);
            System.out.println("Produto adicionado!");
        }
        else {
            System.out.println("Armazém cheio!");
        }
    }

    public void mostrarArmazem(){
        for (Produto produto : produtosEstocados) {
            produto.mostrarDetalhes();
        }
    }


    @Override
    public void removerProduto(int id) {
        boolean removido = false;
        for (Produto produto : produtosEstocados) {
            if(produto.getId() == id){
                produtosEstocados.remove(produto);
                System.out.println(produto.getNome() + " foi removido do Armazém.");
                removido = true;
            }
        }
        if(removido == false){ System.out.println("Produto não encontrado."); }
    }

    @Override
    public Produto buscarProduto(int id) {
        return null;
    }





    //get e set
    public Endereco getEndereco(){ return endereco; }
    public void setEndereco(Endereco endereco){
        this.endereco = endereco;
    }

    public String getNome(){ return nome; }
    public void setNome(String nome){
        this.nome = nome;
    }

    public int getCapacidadeArmazenamento(){ return capacidadeArmazenamento; }
    public void setCapacidadeArmazenamento(int capacidadeArmazenamento){
        if(capacidadeArmazenamento >= 0){
            this.capacidadeArmazenamento = capacidadeArmazenamento;
        }
    }

    
}
