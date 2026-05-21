package br.com.cinema.exception;

public class FilmeNaoEncontradoException extends Exception {

    public FilmeNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}