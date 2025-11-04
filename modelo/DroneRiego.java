package modelo;

import java.util.ArrayList;
import java.util.List;

public class DroneRiego extends Dispositivo implements Medible, Accionable, Registrable {
    private final List<String> log = new ArrayList<>();
    private int potencia = 0;

    public DroneRiego(int id, String nombre, int consumoW, String fabricante) {
        super(id, nombre, consumoW, fabricante);
    }

    @Override
    public String medir() {
        int bateria = 40 + (int)(Math.random() * 60);
        return "Batería: " + bateria + "%";
    }

    @Override
    public void activar() { potencia = 50; }

    @Override
    public void activar(int nivel) { potencia = Math.max(0, Math.min(100, nivel)); }

    @Override
    public void registrar(String evento) { log.add(fechaAhora() + " - " + evento); }

    @Override
    public List<String> historial() { return new ArrayList<>(log); }

    private String fechaAhora() { return "2025-11-03 22:00"; }
}
