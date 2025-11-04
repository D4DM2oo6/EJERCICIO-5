package modelo;

import java.util.ArrayList;
import java.util.List;

public class EstacionMeteo extends Dispositivo implements Medible, Registrable {
    private final List<String> log = new ArrayList<>();

    public EstacionMeteo(int id, String nombre, int consumoW, String fabricante) {
        super(id, nombre, consumoW, fabricante);
    }

    @Override
    public String medir() {
        int temp = 15 + (int)(Math.random() * 15);
        int hum = 30 + (int)(Math.random() * 50);
        return "T=" + temp + "°C, H=" + hum + "%";
    }

    @Override
    public void registrar(String evento) { log.add(fechaAhora() + " - " + evento); }

    @Override
    public List<String> historial() { return new ArrayList<>(log); }

    private String fechaAhora() { return "2025-11-03 22:00"; }
}
