package br.com.cinema.ui;

import br.com.cinema.facade.CinemaFacade;
import br.com.cinema.model.*;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainFX extends Application {

    private CinemaFacade facade = new CinemaFacade();
    private TextArea areaSaida = new TextArea();

    @Override
    public void start(Stage stage) {

        Button btnCadastrarFilme = new Button("Cadastrar Filme");
        Button btnListarFilmes = new Button("Listar Filmes");
        Button btnCriarSessao = new Button("Criar Sessão");
        Button btnVenderIngresso = new Button("Vender Ingresso");

        btnCadastrarFilme.setOnAction(e -> cadastrarFilme());
        btnListarFilmes.setOnAction(e -> listarFilmes());
        btnCriarSessao.setOnAction(e -> criarSessao());
        btnVenderIngresso.setOnAction(e -> venderIngresso());

        areaSaida.setEditable(false);
        areaSaida.setPrefHeight(200);

        VBox layout = new VBox(10,
                btnCadastrarFilme,
                btnListarFilmes,
                btnCriarSessao,
                btnVenderIngresso,
                areaSaida
        );

        layout.setPadding(new Insets(10));

        Scene scene = new Scene(layout, 350, 350);

        stage.setTitle("Sistema de Cinema");
        stage.setScene(scene);
        stage.show();
    }

    private void cadastrarFilme() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Digite os dados do filme (id,titulo,classificacao,duracao)");

        dialog.showAndWait().ifPresent(input -> {

            try {

                String[] dados = input.split(",");

                if (dados.length != 4) {
                    areaSaida.appendText("Formato inválido. Use: id,titulo,classificacao,duracao\n");
                    return;
                }

                int id = Integer.parseInt(dados[0].trim());
                String titulo = dados[1].trim();
                int classificacao = Integer.parseInt(dados[2].trim());
                int duracao = Integer.parseInt(dados[3].trim());

                Filme filme = new Filme(id, titulo, classificacao, duracao);

                facade.cadastrarFilme(filme);

                areaSaida.appendText("Filme cadastrado: " + titulo + "\n");

            } catch (Exception ex) {
                areaSaida.appendText("Erro ao cadastrar filme\n");
            }

        });
    }

    private void listarFilmes() {

        areaSaida.appendText("Filmes cadastrados:\n");

        for (Filme f : facade.listarFilmes()) {
            areaSaida.appendText(f.getId() + " - " + f.getTitulo() + "\n");
        }

        areaSaida.appendText("\n");
    }

    private void criarSessao() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Digite o ID do filme para criar a sessão");

        dialog.showAndWait().ifPresent(input -> {

            try {

                int idFilme = Integer.parseInt(input);

                Filme filme = null;

                for (Filme f : facade.listarFilmes()) {
                    if (f.getId() == idFilme) {
                        filme = f;
                        break;
                    }
                }

                if (filme == null) {
                    areaSaida.appendText("Filme não encontrado\n");
                    return;
                }

                Sala sala = new Sala(1, 10);

                Sessao sessao = new Sessao(
                        facade.listarSessoes().size() + 1,
                        filme,
                        sala,
                        java.time.LocalDateTime.now()
                );

                facade.adicionarSessao(sessao);

                areaSaida.appendText("Sessão criada para filme: " + filme.getTitulo() + "\n");

            } catch (Exception e) {
                areaSaida.appendText("Erro ao criar sessão\n");
            }

        });
    }

    private void venderIngresso() {

        TextInputDialog dialog = new TextInputDialog();
        dialog.setHeaderText("Digite: idSessao,numeroAssento,meia(true/false)");

        dialog.showAndWait().ifPresent(input -> {

            try {

                String[] dados = input.split(",");

                int idSessao = Integer.parseInt(dados[0].trim());
                int assento = Integer.parseInt(dados[1].trim());
                boolean meia = Boolean.parseBoolean(dados[2].trim());

                Ingresso ingresso = facade.venderIngresso(idSessao, assento, meia);

                int numeroAssento = ingresso.getAssento().getNumero();

                if (ingresso instanceof MeiaEntrada) {
                    areaSaida.appendText("Ingresso vendido: assento " + numeroAssento + " (meia entrada)" + "\n");
                } else {
                    areaSaida.appendText("Ingresso vendido: assento " + numeroAssento + " (entrada comum)" + "\n");
                }

            } catch (Exception e) {
                areaSaida.appendText("Erro ao vender ingresso: " + e.getMessage() + "\n");
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}