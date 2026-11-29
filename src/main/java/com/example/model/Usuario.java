package com.example.model;

public abstract class Usuario {
    private String nome;
    private int idade;

    //construtor padrão
    public Usuario(){
        setNome("A definir");
        setIdade(20);
    }

    //construtor parametrizado
    public Usuario(String nome, int idade){
        setNome(nome);
        setIdade(idade);
    }


    //get e set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        if(idade >= 18){
            this.idade = idade;
        }
    }

    
}
