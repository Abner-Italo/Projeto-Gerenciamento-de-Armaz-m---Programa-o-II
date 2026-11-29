package com.example.model;

public class Bebida extends ProdutoPerecivel implements Fragil{
    private int volume;
    private boolean alcoolica;

    //consrtutor padrão
    public Bebida(){
        super();
        this.volume = 0;
        setAlcoolica(false);
        System.out.println("Bebida criada!");
    }

    //construtor parametrizado
    public Bebida(String nome, int id, double preco, int peso, int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao, String dataValidade, int temperaturaConservacao, boolean alcoolica, int volume){
        super(nome, id, preco, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao, dataValidade, temperaturaConservacao);
        setAlcoolica(alcoolica);
        setVolume(volume);
        System.out.println("Bebida criada!");
    }




    @Override
    public double getTaxaEmbalagemEspecial() {
        return 8.0;
    }

    @Override
    public String getInstrucoesManuseio() {
        return "Transportar na posição vertical.";
    }



    //get e set
    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        if(volume >= 0){
            this.volume = volume;
        }
    }

    public boolean isAlcoolica() {
        return alcoolica;
    }

    public void setAlcoolica(boolean alcoolica) {
        this.alcoolica = alcoolica;
    }
    


    
}
