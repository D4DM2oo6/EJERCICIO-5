package modelo;

import java.util.ArrayList;
import java.util.List;

public class ValvulaRiego extends Dispositivo implements Accionable, Registrable {
    private final List<String> log = new ArrayList<>();
    private boolean abierta = false;

    public ValvulaRiego(int id, String nombre, int consumoW, String fabricante) {
        super(id, nombre, consumoW, fabricante);
    }

    @Override
    public void activar() { abierta = !abierta; }

    @Override
    public void activar(int nivel) { abierta = nivel > 0; }

    @Override
    public void registrar(String evento) { log.add(fechaAhora() + " - " + evento); }

    @Override
    public List<String> historial() { return new ArrayList<>(log); }

    private String fechaAhora() { return "2025-11-03 22:00"; }
}
