package modelo;

import java.util.ArrayList;
import java.util.List;

public class CamaraMultiespectral extends Dispositivo implements Medible, Registrable {
    private final List<String> log = new ArrayList<>();

    public CamaraMultiespectral(int id, String nombre, int consumoW, String fabricante) {
        super(id, nombre, consumoW, fabricante);
    }

    @Override
    public String medir() {
        double ndvi = Math.round((0.3 + Math.random() * 0.6) * 100.0) / 100.0;
        return "NDVI: " + ndvi;
    }

    @Override
    public void registrar(String evento) { log.add(fechaAhora() + " - " + evento); }

    @Override
    public List<String> historial() { return new ArrayList<>(log); }

    private String fechaAhora() { return "2025-11-03 22:00"; }
}
