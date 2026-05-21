package br.com.cinema.facade;

import br.com.cinema.model.Filme;
import br.com.cinema.model.Ingresso;
import br.com.cinema.model.Sessao;
import br.com.cinema.service.FilmeService;
import br.com.cinema.service.SessaoService;

import java.util.List;

public class CinemaFacade {

    private FilmeService filmeService;
    private SessaoService sessaoService;

    public CinemaFacade() {
        filmeService = new FilmeService();
        sessaoService = new SessaoService();
    }

    public void cadastrarFilme(Filme filme) {
        filmeService.cadastrar(filme);
    }

    public List<Filme> listarFilmes() {
        return filmeService.listar();
    }

    public List<Sessao> listarSessoes() {
        return sessaoService.listarSessoes();
    }

    public Ingresso venderIngresso(int idSessao, int numeroAssento, boolean meia)
            throws Exception {
        return sessaoService.venderIngresso(idSessao, numeroAssento, meia);
    }

    public void adicionarSessao(Sessao sessao) {
        sessaoService.adicionarSessao((sessao));
    }
}