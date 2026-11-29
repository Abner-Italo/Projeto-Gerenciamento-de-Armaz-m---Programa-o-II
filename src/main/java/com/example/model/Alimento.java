package com.example.model;

public class Alimento extends ProdutoPerecivel{
    private String categoria;
    private boolean organico;

    //construtor padrão
    public Alimento(){
        super();
        setCategoria("A definir");
        setOrganico(false);
        System.out.println("Alimento criado!");
    }

    //construtor parametrizado
    public Alimento(String nome, String descricao, double preco, int peso, int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao, String dataValidade, int temperaturaConservacao, String categoria, boolean organico){
        super(nome, descricao, preco, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao, dataValidade, temperaturaConservacao);
        setCategoria(categoria);
        setOrganico(organico);
        System.out.println("Alimento criado!");
    }

    //get e set
    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public boolean isOrganico() {
        return organico;
    }

    public void setOrganico(boolean organico) {
        this.organico = organico;
    }

    
    

    
    
}
