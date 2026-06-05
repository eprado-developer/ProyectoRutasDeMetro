package modelo;

public class Pasajero {
    private String idPasajero;
    private String nombre;
    private Estacion estacionActual;
    private int viajesRealizados;

    public Pasajero(String id, String nombre, Estacion estacionActual) {
        this.idPasajero = id;
        this.nombre = nombre;
        this.estacionActual = estacionActual;
        this.viajesRealizados = 0;
    }

    public String getIdPasajero() { return idPasajero; }
    public String getNombre() { return nombre; }
    public Estacion getEstacionActual() { return estacionActual; }
    public void setEstacionActual(Estacion estacionActual) { this.estacionActual = estacionActual; }
    public int getViajesRealizados() { return viajesRealizados; }
    public void incrementarViajes() { viajesRealizados++; }

    @Override
    public String toString() {
        return nombre + " (ID:" + idPasajero + ") en " + estacionActual.getNombre();
    }
}