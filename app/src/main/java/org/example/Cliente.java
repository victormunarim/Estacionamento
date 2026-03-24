package org.example;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private final String nome;

    private final String telefone;

    private ArrayList<Veiculo> veiculos;

    public Cliente(String nome, String telefone) {
        this.nome = nome;
        this.telefone = telefone;
        this.veiculos = new ArrayList<Veiculo>();
    }

    public void adicionarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
    }
}