package br.com.cinema.model;

public class MeiaEntrada extends Ingresso {

    public MeiaEntrada(int id, Sessao sessao, Assento assento) {
        super(id, sessao, assento);
        this.preco = calcularPreco();
    }

    @Override
    public double calcularPreco() {
        return 15.0;
    }
}