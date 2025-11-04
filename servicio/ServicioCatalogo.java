package servicio;

import modelo.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class ServicioCatalogo {
    private final List<Dispositivo> items = new ArrayList<>();

    public void initDatos() {
        items.add(new SensorSuelo(1, "Higrómetro A1", 3, "AgroSense"));
        items.add(new EstacionMeteo(2, "Meteo UVG", 12, "ClimaTech"));
        items.add(new ValvulaRiego(3, "Válvula Norte", 8, "Irriga"));
        items.add(new DroneRiego(4, "Drone R1", 40, "SkyAgro"));
        items.add(new CamaraMultiespectral(5, "Cámara MS-200", 9, "OptiField"));
        items.add(new RociadorParcela(6, "Rociador 10x", 15, "Irriga"));
        items.add(new SensorSuelo(7, "Higrómetro B2", 3, "AgroSense"));
        items.add(new EstacionMeteo(8, "Meteo Central", 14, "ClimaTech"));
        items.add(new ValvulaRiego(9, "Válvula Sur", 7, "Irriga"));
        items.add(new DroneRiego(10, "Drone R2", 42, "SkyAgro"));
    }

    public List<Dispositivo> listar() {
        return new ArrayList<>(items);
    }

    public Dispositivo buscar(int id) {
        for (Dispositivo d : items) if (d.getId() == id) return d;
        return null;
    }

    public List<Dispositivo> buscar(String nombre) {
        String q = nombre == null ? "" : nombre.trim().toLowerCase(Locale.ROOT);
        List<Dispositivo> res = new ArrayList<>();
        for (Dispositivo d : items) {
            if (d.getNombre().toLowerCase(Locale.ROOT).contains(q)) res.add(d);
        }
        return res;
    }

    public List<Dispositivo> ordenarPorConsumo() {
        List<Dispositivo> copia = new ArrayList<>(items);
        Collections.sort(copia); 
        return copia;
    }
}
