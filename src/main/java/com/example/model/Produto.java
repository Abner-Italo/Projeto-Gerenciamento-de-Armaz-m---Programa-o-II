package com.example.model;

public abstract class Produto {
    private String nome;
    private String descricao;
    private double preco;
    private int peso;
    private int quantidadeEstoque;
    private int estoqueMinimo;
    private int tempoSeparacao;

    //construtor padrão
    public Produto(){
        setNome("A definir");
        setDescricao("Não definido");
        this.quantidadeEstoque = 0;
        this.estoqueMinimo = 0;
        this.tempoSeparacao = 0;
        System.out.println("Produto criado!");
    }

    //construtor parametrizado
    public Produto(String nome, String descricao, double preco, int peso, int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao){
        setNome(nome);
        setDescricao(descricao);
        setPeso(peso);
        setQuantidadeEstoque(quantidadeEstoque);
        setEstoqueMinimo(estoqueMinimo);
        setTempoSeparacao(tempoSeparacao);
        System.out.println("Produto criado!");
    }


    public void mostrarDetalhes(){
        System.out.println("-----------------------");
        System.out.println("Nome: " + getNome());
        System.out.println("Descrição: " + getDescricao());
        System.out.println("Preço: " + getPreco());
        System.out.println("Tempo de separação: " + getTempoSeparacao() + " minutos");
        System.out.println("-----------------------");
    }



    //get e set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
            this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if(preco >= 0){
            this.preco = preco;
        }

    }

    public int getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        if(peso > 0){
            this.peso = peso;
        }
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if(quantidadeEstoque > 0){
            this.quantidadeEstoque = quantidadeEstoque;
        }
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
        if(estoqueMinimo > 0){
            this.estoqueMinimo = estoqueMinimo;
        }
    }

    public int getTempoSeparacao() {
        return tempoSeparacao;
    }

    public void setTempoSeparacao(int tempoSeparacao) {
        if(tempoSeparacao > 0){
            this.tempoSeparacao = tempoSeparacao;
        }
    }

    

    
}
