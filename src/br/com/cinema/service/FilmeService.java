package br.com.cinema.service;

import br.com.cinema.model.Filme;
import br.com.cinema.repositorio.Persistencia;
import br.com.cinema.repositorio.PersistenciaSerializacao;
import br.com.cinema.exception.FilmeNaoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class FilmeService {

    private List<Filme> filmes;
    private Persistencia<Filme> persistencia;

    public FilmeService() {
        persistencia = new PersistenciaSerializacao<>("filmes.dat");
        filmes = persistencia.carregar();
    }

    public void cadastrar(Filme filme) {
        filmes.add(filme);
        persistencia.salvar(filmes);
    }

    public List<Filme> listar() {
        return filmes;
    }

    public Filme buscarPorId(int id) throws FilmeNaoEncontradoException {

        for (Filme filme : filmes) {
            if (filme.getId() == id) {
                return filme;
            }
        }
        throw new FilmeNaoEncontradoException("Filme com ID " + id + " não encontrado.");
    }
}