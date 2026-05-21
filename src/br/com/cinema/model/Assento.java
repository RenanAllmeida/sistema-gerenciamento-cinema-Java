package br.com.cinema.model;

import java.io.Serializable;

public class Assento implements Serializable {

    private int numero;
    private boolean ocupado;

    public Assento(int numero) {
        this.numero = numero;
        this.ocupado = false;
    }

    public int getNumero() {
        return numero;
    }
    public boolean isOcupado() {
        return ocupado;
    }
    public void ocupar() {
        this.ocupado = true;
    }
}