package com.example.model;

public class Eletronico extends Produto implements Fragil{
    private int voltagem;
    private int tempoGarantia;

    //construtor padrão
    public Eletronico(){
        super();
        this.voltagem = 0;
        this.tempoGarantia = 0;
        System.out.println("Eletrônico criado!");

    }

    //construtor parametrizado
    public Eletronico(String nome, int id, double preco, int peso, int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao, int voltagem, int tempoGarantia){
        super(nome, id, preco, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao);
        setVoltagem(voltagem);
        setTempoGarantia(tempoGarantia);
        System.out.println("Eletrônico criado!");
    }

    @Override 
    public double getTaxaEmbalagemEspecial(){
        return 15;
    }

    @Override
    public String getInstrucoesManuseio() {
        return "Manter longe de impactos.";
    }

    public int getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(int voltagem) {
        if(voltagem == 110 || voltagem == 220){
            this.voltagem = voltagem;
        }
    }

    public int getTempoGarantia() {
        return tempoGarantia;
    }

    public void setTempoGarantia(int tempoGarantia) {
        if(tempoGarantia > 0){
            this.tempoGarantia = tempoGarantia;
        }
    }


    
}
