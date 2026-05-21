package br.com.cinema.repositorio;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaCSV<T> implements Persistencia<T> {

    private String arquivo;

    public PersistenciaCSV(String arquivo) {
        this.arquivo = arquivo;
    }

    @Override
    public void salvar(List<T> dados) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(arquivo))) {

            for (T obj : dados) {
                writer.println(obj.toString());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<T> carregar() {

        List<T> lista = new ArrayList<>();

        File file = new File(arquivo);

        if (!file.exists()) {
            return lista;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String linha;

            while ((linha = reader.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return lista;
    }
}