package br.com.cinema.model;

import java.io.Serializable;

public abstract class Ingresso implements Serializable {

    protected int id;
    protected Sessao sessao;
    protected Assento assento;
    protected double preco;

    public Ingresso(int id, Sessao sessao, Assento assento) {
        this.id = id;
        this.sessao = sessao;
        this.assento = assento;
    }

    public abstract double calcularPreco();

    public double getPreco() {
        return preco;
    }

    public Assento getAssento(){
        return assento;
    }

    public Sessao getSessao(){
        return sessao;
    }

    public int getId(){
        return id;
    }
}