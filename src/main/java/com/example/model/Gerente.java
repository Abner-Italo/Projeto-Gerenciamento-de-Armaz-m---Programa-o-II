package com.example.model;

import java.util.ArrayList;
import java.util.List;

public class Gerente extends Usuario{
    private List<Armazem> armazens;


    //construtor padrão
    public Gerente(){
        super();

        armazens = new ArrayList<>();
    }

    //construtor parametrizado
    public Gerente(String nome, int idade){
        super(nome, idade);

        armazens = new ArrayList<>();
    }


    public void adicionarArmazem(Armazem armazem){
        armazens.add(armazem);
        System.out.println("Armazém adicionado!");
    }

    

    public void mostrarDetalhes(){
        System.out.println("--------------------");
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getIdade());
        System.out.println("--------------------");
    }
    
}
