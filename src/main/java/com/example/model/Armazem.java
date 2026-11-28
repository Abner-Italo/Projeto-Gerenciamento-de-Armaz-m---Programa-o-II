package com.example.model;

public class Armazem {
    private Endereco endereco;
    private String nome;
    private int capacidadeArmazenamento;

    //construtor padrão
    public Armazem(){
        System.out.println("Sem endereço");
        setNome("A definir");
        setCapacidadeArmazenamento(0);
    }

    //construtor parametrizado
    public Armazem(Endereco endereco, String nome, int capacidadeArmazenamento){
        setEndereco(endereco);
        setNome(nome);
        setCapacidadeArmazenamento(capacidadeArmazenamento);
        System.out.println("Armazem criado!");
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
