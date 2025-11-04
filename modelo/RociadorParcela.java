package modelo;

import java.util.ArrayList;
import java.util.List;

public class RociadorParcela extends Dispositivo implements Accionable, Registrable {
    private final List<String> log = new ArrayList<>();
    private int caudal = 0;

    public RociadorParcela(int id, String nombre, int consumoW, String fabricante) {
        super(id, nombre, consumoW, fabricante);
    }

    @Override
    public void activar() { caudal = 1; }

    @Override
    public void activar(int nivel) { caudal = Math.max(0, Math.min(5, nivel)); }

    @Override
    public void registrar(String evento) { log.add(fechaAhora() + " - " + evento); }

    @Override
    public List<String> historial() { return new ArrayList<>(log); }

    private String fechaAhora() { return "2025-11-03 22:00"; }
}
