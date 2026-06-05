package modelo;

import java.time.LocalDateTime;

public class ConsultaRuta {
    private Estacion origen;
    private Estacion destino;
    private int tiempoTotal;
    private LocalDateTime timestamp;

    public ConsultaRuta(Estacion origen, Estacion destino, int tiempoTotal) {
        this.origen = origen;
        this.destino = destino;
        this.tiempoTotal = tiempoTotal;
        this.timestamp = LocalDateTime.now();
    }

    public Estacion getOrigen() { return origen; }
    public Estacion getDestino() { return destino; }
    public int getTiempoTotal() { return tiempoTotal; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return String.format("[%s] %s -> %s : %d min",
                timestamp.toString().substring(0, 19),
                origen.getNombre(), destino.getNombre(), tiempoTotal);
    }
}