package org.example;

import java.time.Duration;
import java.time.LocalDateTime;

public class App {
    public static void main(String[] args) {
        Estacionamento estacionamento = new Estacionamento();
        Cliente c1 = new Cliente("Daniel", "3");
        Veiculo v1 = new Veiculo("DOOF","C3","Cinza");

        Permanencia p1 = estacionamento.registrarEntrada(v1,c1);
        IO.println("Valor: "+estacionamento.registrarSaida(p1));
    }
}
