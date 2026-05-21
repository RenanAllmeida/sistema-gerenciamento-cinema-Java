package br.com.cinema.repositorio;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaSerializacao<T> implements Persistencia<T> {

    private String arquivo;

    public PersistenciaSerializacao(String arquivo) {
        this.arquivo = arquivo;
    }

    @Override
    public void salvar(List<T> dados) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(arquivo))) {
            oos.writeObject(dados);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<T> carregar() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(arquivo))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}