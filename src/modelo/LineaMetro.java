package modelo;

import estructuras.ListaDoblementeEnlazadas;

public class LineaMetro {
    private String codigoLinea;
    private String nombre;
    private ListaDoblementeEnlazadas<Estacion> estaciones;

    public LineaMetro(String codigo, String nombre) {
        this.codigoLinea = codigo;
        this.nombre = nombre;
        this.estaciones = new ListaDoblementeEnlazadas<>();
    }

    public String getCodigoLinea() { return codigoLinea; }
    public String getNombre() { return nombre; }
    public ListaDoblementeEnlazadas<Estacion> getEstaciones() { return estaciones; }

    public void agregarEstacion(Estacion e) {
        estaciones.addLast(e);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(nombre + " (" + codigoLinea + "): ");
        for (int i = 0; i < estaciones.size(); i++) {
            sb.append(estaciones.get(i).getNombre());
            if (i < estaciones.size() - 1) sb.append(" -> ");
        }
        return sb.toString();
    }
}