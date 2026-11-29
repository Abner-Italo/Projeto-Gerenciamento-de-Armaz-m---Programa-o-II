package com.example.model;

public abstract class ProdutoPerecivel extends Produto{
    private String dataValidade;
    private int temperaturaConservacao;

    //construtor padrão
    public ProdutoPerecivel(){
        super();
        setDataValidade("A definir");
    }
    
    //construtor parametrizado
    public ProdutoPerecivel(String nome, String descricao, double preco, int peso, int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao, String dataValidade, int temperaturaConservacao){
        super(nome, descricao, preco, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao);
        setDataValidade(dataValidade);
        setTemperaturaConservacao(temperaturaConservacao);
    }
    //get e set
    public String getDataValidade() {
        return dataValidade;
    }
    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }
    public int getTemperaturaConservacao() {
        return temperaturaConservacao;
    }
    public void setTemperaturaConservacao(int temperaturaConservacao) {
        if(temperaturaConservacao >= -100 && temperaturaConservacao <= 100){
            this.temperaturaConservacao = temperaturaConservacao;
        }
    }

    
}
