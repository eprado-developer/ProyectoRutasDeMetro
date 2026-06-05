package modelo;

import java.util.Objects;

public class Estacion {
    private String nombre;
    private String id;

    public Estacion(String nombre) {
        this.nombre = nombre;
        this.id = nombre.toLowerCase().replace(" ", "_");
    }

    public String getNombre() { return nombre; }
    public String getId() { return id; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estacion estacion = (Estacion) o;
        return Objects.equals(id, estacion.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return nombre;
    }
}