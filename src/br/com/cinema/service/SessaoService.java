package br.com.cinema.service;

import br.com.cinema.model.*;
import br.com.cinema.exception.AssentoOcupadoException;

import java.util.ArrayList;
import java.util.List;

public class SessaoService {

    private List<Sessao> sessoes;
    private List<Ingresso> ingressos;

    public SessaoService() {
        this.sessoes = new ArrayList<>();
        this.ingressos = new ArrayList<>();
    }

    public void adicionarSessao(Sessao sessao) {
        sessoes.add(sessao);
    }

    public Ingresso venderIngresso(int idSessao, int numeroAssento, boolean meia)
            throws AssentoOcupadoException {

        Sessao sessao = null;

        for (Sessao s : sessoes) {
            if (s.getId() == idSessao) {
                sessao = s;
                break;
            }
        }

        if (sessao == null) {
            return null;
        }

        Assento assento = null;

        for (Assento a : sessao.getSala().getAssentos()) {
            if (a.getNumero() == numeroAssento) {
                assento = a;
                break;
            }
        }

        if (assento == null) {
            return null;
        }

        if (assento.isOcupado()) {
            throw new AssentoOcupadoException("Assento já está ocupado.");
        }

        Ingresso ingresso;

        int novoId = ingressos.size() + 1;

        if (meia) {
            ingresso = new MeiaEntrada(novoId, sessao, assento);
        } else {
            ingresso = new Inteira(novoId, sessao, assento);
        }

        assento.ocupar();

        ingressos.add(ingresso);

        return ingresso;
    }

    public List<Sessao> listarSessoes() {
        return sessoes;
    }

    public List<Ingresso> listarIngressos() {
        return ingressos;
    }
}