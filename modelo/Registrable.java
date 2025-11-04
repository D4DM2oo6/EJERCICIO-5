package modelo;

import java.util.List;

public interface Registrable {
    void registrar(String evento);
    List<String> historial();
}
