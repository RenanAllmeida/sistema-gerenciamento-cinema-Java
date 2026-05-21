package br.com.cinema.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Sala implements Serializable {

    private int id;
    private int capacidade;
    private List<Assento> assentos;

    public Sala(int id, int capacidade) {
        this.id = id;
        this.capacidade = capacidade;
        this.assentos = new ArrayList<>();

        for (int i = 1; i <= capacidade; i++) {
            assentos.add(new Assento(i));
        }
    }

    public int getId() { return id; }
    public List<Assento> getAssentos() { return assentos; }
}