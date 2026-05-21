package br.com.cinema;

import br.com.cinema.facade.CinemaFacade;
import br.com.cinema.model.Filme;
import br.com.cinema.model.Sala;
import br.com.cinema.model.Sessao;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) throws Exception {

        CinemaFacade facade = new CinemaFacade();

        Filme filme = new Filme(1, "Vingadores", 12, 120);
        facade.cadastrarFilme(filme);

        System.out.println("Filmes cadastrados:");
        facade.listarFilmes().forEach(f ->
                System.out.println(f.getTitulo()));

        Sala sala = new Sala(1, 10);

        Sessao sessao = new Sessao(1, filme, sala, LocalDateTime.now());

        facade.adicionarSessao(sessao);

        facade.venderIngresso(1, 3, false);
        System.out.println("Ingresso vendido com sucesso!");
    }
}