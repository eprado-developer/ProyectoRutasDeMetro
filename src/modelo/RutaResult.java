package modelo;

import estructuras.ListaDoblementeEnlazadas;

public class RutaResult {
    private ListaDoblementeEnlazadas<Estacion> estaciones;
    private int tiempoTotal;

    public RutaResult(ListaDoblementeEnlazadas<Estacion> estaciones, int tiempoTotal) {
        this.estaciones = estaciones;
        this.tiempoTotal = tiempoTotal;
    }

    public ListaDoblementeEnlazadas<Estacion> getEstaciones() { return estaciones; }
    public int getTiempoTotal() { return tiempoTotal; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Ruta más corta: ");
        for (int i = 0; i < estaciones.size(); i++) {
            sb.append(estaciones.get(i).getNombre());
            if (i < estaciones.size() - 1) sb.append(" → ");
        }
        sb.append(" | Tiempo total: ").append(tiempoTotal).append(" minutos");
        return sb.toString();
    }
}