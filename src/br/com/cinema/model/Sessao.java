package br.com.cinema.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Sessao implements Serializable {

    private int id;
    private Filme filme;
    private Sala sala;
    private LocalDateTime dataHora;

    public Sessao(int id, Filme filme, Sala sala, LocalDateTime dataHora) {
        this.id = id;
        this.filme = filme;
        this.sala = sala;
        this.dataHora = dataHora;
    }

    public int getId() { return id; }
    public Filme getFilme() { return filme; }
    public Sala getSala() { return sala; }
}