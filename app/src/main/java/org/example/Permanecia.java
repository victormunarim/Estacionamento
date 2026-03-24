import java.time.Duration;
import java.time.LocalDateTime;

public class Permanecia {
    private final LocalDateTime dataEntrada;

    private final LocalDateTime dataSaida;

    private final double valorPago;

    public Permanecia(LocalDateTime dataEntrada, LocalDateTime dataSaida, double valorPago) {
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
        this.valorPago = valorPago;
    }

    public double calcularValor() {
        Duration duracao = Duration.between(dataEntrada, dataSaida);

        long minutos = duracao.toMinutes();
        long horas = duracao.toHours();

        if (minutos <= 15 && horas == 0) {
            return 0.0;
        }

        if (minutos > 0 && horas > 0) {
            return (horas + 1) * 5;
        }

        return horas * 5;
    }
}
