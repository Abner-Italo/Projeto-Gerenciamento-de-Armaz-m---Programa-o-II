package com.example.model;

public class Endereco {
    private int numero;
    private String rua;
    private String cidade;

    public Endereco(){
        setNumero(0);
        setRua("A definir");
        setCidade("A definir");
    }

    public Endereco(int numero, String rua, String cidade){
        setNumero(numero);
        setRua(rua);
        setCidade(cidade);
        System.out.println("Endereço criado!");
    }

    public int getNumero(){ return numero; }
    public void setNumero(int numero){
        if(numero >= 0){
            this.numero = numero;
        }
    }

    public String getRua(){ return rua; }
    public void setRua(String rua) {
        this.rua = rua;
    }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade){
        this.cidade = cidade;
    }

    public void mostrarDetalhes(){
        System.out.println("--------------------------");
        System.out.println("Cidade: " + getCidade());
        System.out.println("Rua: " + getRua());
        System.out.println("Número: " + getNumero());
        System.out.println("--------------------------");
    }
}
