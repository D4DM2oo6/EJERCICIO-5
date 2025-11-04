package modelo;

import java.util.Objects;

public abstract class Dispositivo implements Comparable<Dispositivo> {
    private int id;
    private String nombre;
    private int consumoW;
    private String fabricante;

    public Dispositivo(int id, String nombre, int consumoW, String fabricante) {
        this.id = id;
        this.nombre = nombre;
        this.consumoW = consumoW;
        this.fabricante = fabricante;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getConsumoW() { return consumoW; }
    public String getFabricante() { return fabricante; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setConsumoW(int consumoW) { this.consumoW = consumoW; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    @Override
    public int compareTo(Dispositivo o) {
        return Integer.compare(this.consumoW, o.getConsumoW());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dispositivo)) return false;
        Dispositivo that = (Dispositivo) o;
        return id == that.id;
    }

    @Override
    public int hashCode() { return java.util.Objects.hash(id); }

    @Override
    public String toString() {
        return nombre + " (" + fabricante + "), " + consumoW + "W";
    }
}
