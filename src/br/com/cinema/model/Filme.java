package br.com.cinema.model;

import java.io.Serializable;

public class Filme implements Serializable {

	private int id;
	private String titulo;
	private int classificacaoIndicativa;
	private int duracao;

	public Filme(int id, String titulo, int classificacaoIndicativa, int duracao) {
		this.id = id;
		this.titulo = titulo;
		this.classificacaoIndicativa = classificacaoIndicativa;
		this.duracao = duracao;
	    }

	public int getId() { return id; }
	public String getTitulo() { return titulo; }
	public int getClassificacaoIndicativa() { return classificacaoIndicativa; }
	public int getDuracao() { return duracao; }
	
	}


