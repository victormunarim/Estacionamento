package org.example;

import java.time.Duration;
import java.time.LocalDateTime;

public class Permanencia {
    private LocalDateTime dataEntrada;

    private LocalDateTime dataSaida;

    private double valorPago;

    public Permanencia() {
        this.dataEntrada = null;
        this.dataSaida = null;
        this.valorPago=0;
    }

    public double calcularValor() {
        this.dataSaida=LocalDateTime.now();
        Duration duracao = Duration.between(dataEntrada, dataSaida);

        long minutos = duracao.toMinutes();
        long horas = duracao.toHours();
        if (minutos>15 && horas==0){
            return 5;
        }
        if (minutos <= 15 && horas == 0) {
            return 0.0;
        }

        if (minutos > 0 && horas > 0) {
            return (horas + 1) * 5;
        }

        return horas * 5;
    }
    public void registrarEntrada(){
        this.dataEntrada=LocalDateTime.now();
    }
}
