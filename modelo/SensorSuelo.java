package modelo;

import java.util.ArrayList;
import java.util.List;

public class SensorSuelo extends Dispositivo implements Medible, Registrable {
    private final List<String> log = new ArrayList<>();

    public SensorSuelo(int id, String nombre, int consumoW, String fabricante) {
        super(id, nombre, consumoW, fabricante);
    }

    @Override
    public String medir() {
        int humedad = 20 + (int)(Math.random() * 60);
        return "Humedad del suelo: " + humedad + "%";
    }

    @Override
    public void registrar(String evento) { log.add(fechaAhora() + " - " + evento); }

    @Override
    public List<String> historial() { return new ArrayList<>(log); }

    private String fechaAhora() { return "2025-11-03 22:00"; }
}
