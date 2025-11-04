package sistema;

import modelo.*;
import servicio.ServicioCatalogo;

import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Sistema {
    private final Mensajero out;
    private ServicioCatalogo servicio;

    public Sistema(Mensajero out) {
        this.out = out;
    }

    public void iniciarConsola() {
        this.servicio = new ServicioCatalogo();
        this.servicio.initDatos();

        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        out.info("=== Ejercicio 5 - Interfaces (Consola) ===");
        out.info(mensajeBienvenida());

        int opcion = -1;
        while (opcion != 0) { // condición explícita; NO while(true)
            mostrarMenu();
            opcion = leerEntero(sc, "Elige una opción: ");
            switch (opcion) {
                case 1 -> listar();
                case 2 -> buscarPorId(sc);
                case 3 -> buscarPorNombre(sc);
                case 4 -> ordenarPorConsumo();
                case 5 -> medir(sc);
                case 6 -> activar(sc);
                case 7 -> activarConNivel(sc);
                case 8 -> historial(sc);
                case 0 -> out.info("Saliendo... ¡Gracias!");
                default -> out.info("Opción inválida.");
            }
        }
    }

    private void mostrarMenu() {
        String menu = ""
            + "-------------------------------\n"
            + "1. Listar dispositivos\n"
            + "2. Buscar por ID\n"
            + "3. Buscar por nombre\n"
            + "4. Ordenar por consumo\n"
            + "5. Medir\n"
            + "6. Activar\n"
            + "7. Activar con nivel\n"
            + "8. Ver historial\n"
            + "0. Salir\n"
            + "-------------------------------\n";
        out.info(menu);
    }

    private int leerEntero(Scanner sc, String prompt) {
        out.info(prompt);
        try {
            String linea = sc.nextLine();
            return Integer.parseInt(linea.trim());
        } catch (Exception e) {
            return -1;
        }
    }

    private String leerLinea(Scanner sc, String prompt) {
        out.info(prompt);
        return sc.nextLine();
    }

    // ---- Mensajes ----
    public String mensajeBienvenida() {
        return "Catálogo listo. Equipos de ejemplo cargados.";
    }

    public String mensajeErrorBusqueda() {
        return "No se encontró el dispositivo con ese criterio.";
    }

    public String formatearDetalle(Dispositivo d) {
        if (d == null) return "Sin selección.";
        StringBuilder sb = new StringBuilder();
        sb.append("ID: ").append(d.getId()).append("\n");
        sb.append("Nombre: ").append(d.getNombre()).append("\n");
        sb.append("Fabricante: ").append(d.getFabricante()).append("\n");
        sb.append("Consumo (W): ").append(d.getConsumoW()).append("\n");
        sb.append("Capacidades: ");
        sb.append(d instanceof Medible ? "[Medible] " : "");
        sb.append(d instanceof Accionable ? "[Accionable] " : "");
        sb.append(d instanceof Registrable ? "[Registrable] " : "");
        return sb.toString();
    }

    // ---- Casos de uso ----
    private void listar() {
        List<Dispositivo> datos = servicio.listar();
        if (datos.isEmpty()) { out.info("No hay dispositivos."); return; }
        out.info("ID | Nombre | Tipo | ConsumoW | Fabricante | Caps");
        for (Dispositivo d : datos) {
            String caps = (d instanceof Medible ? "[M]" : "") +
                          (d instanceof Accionable ? "[A]" : "") +
                          (d instanceof Registrable ? "[R]" : "");
            out.info(d.getId() + " | " + d.getNombre() + " | " + d.getClass().getSimpleName()
                    + " | " + d.getConsumoW() + " | " + d.getFabricante() + " | " + caps);
        }
    }

    private void buscarPorId(Scanner sc) {
        int id = leerEntero(sc, "Ingresa ID: ");
        Dispositivo d = servicio.buscar(id);
        if (d == null) { out.info(mensajeErrorBusqueda()); return; }
        out.info(formatearDetalle(d));
    }

    private void buscarPorNombre(Scanner sc) {
        String q = leerLinea(sc, "Ingresa nombre (o parte): ");
        List<Dispositivo> res = servicio.buscar(q);
        if (res.isEmpty()) { out.info(mensajeErrorBusqueda()); return; }
        for (Dispositivo d : res) out.info(formatearDetalle(d));
    }

    private void ordenarPorConsumo() {
        List<Dispositivo> datos = servicio.ordenarPorConsumo();
        if (datos.isEmpty()) { out.info("No hay dispositivos."); return; }
        out.info("Ordenado por consumo (ascendente):");
        for (Dispositivo d : datos) {
            out.info(d.getConsumoW() + "W - " + d.getNombre() + " (" + d.getId() + ")");
        }
    }

    private Dispositivo seleccionar(Scanner sc, String prompt) {
        int id = leerEntero(sc, prompt + " (ID): ");
        return servicio.buscar(id);
    }

    private void medir(Scanner sc) {
        Dispositivo d = seleccionar(sc, "Selecciona dispositivo para MEDIR");
        if (d == null) { out.info(mensajeErrorBusqueda()); return; }
        out.info(medirSiAplica(d));
    }

    private void activar(Scanner sc) {
        Dispositivo d = seleccionar(sc, "Selecciona dispositivo para ACTIVAR");
        if (d == null) { out.info(mensajeErrorBusqueda()); return; }
        out.info(activarSiAplica(d));
    }

    private void activarConNivel(Scanner sc) {
        Dispositivo d = seleccionar(sc, "Selecciona dispositivo para ACTIVAR CON NIVEL");
        if (d == null) { out.info(mensajeErrorBusqueda()); return; }
        int nivel = leerEntero(sc, "Nivel (0-100 recomendado): ");
        out.info(activarConNivelSiAplica(d, nivel));
    }

    private void historial(Scanner sc) {
        Dispositivo d = seleccionar(sc, "Selecciona dispositivo para VER HISTORIAL");
        if (d == null) { out.info(mensajeErrorBusqueda()); return; }
        out.info(historialSiAplica(d));
    }

    // ---- Operaciones según capacidades ----
    public String medirSiAplica(Dispositivo d) {
        if (d instanceof Medible m) {
            String lectura = m.medir();
            if (d instanceof Registrable r) r.registrar("Medición: " + lectura);
            return "Medición -> " + lectura;
        }
        return "Este dispositivo no es medible.";
    }

    public String activarSiAplica(Dispositivo d) {
        if (d instanceof Accionable a) {
            a.activar();
            if (d instanceof Registrable r) r.registrar("Activación por defecto");
            return "Acción ejecutada: activar().";
        }
        return "Este dispositivo no es accionable.";
    }

    public String activarConNivelSiAplica(Dispositivo d, int nivel) {
        if (d instanceof Accionable a) {
            a.activar(nivel);
            if (d instanceof Registrable r) r.registrar("Activación con nivel " + nivel);
            return "Acción ejecutada: activar(" + nivel + ").";
        }
        return "Este dispositivo no es accionable.";
    }

    public String historialSiAplica(Dispositivo d) {
        if (d instanceof Registrable r) {
            List<String> h = r.historial();
            if (h.isEmpty()) return "Historial vacío.";
            return String.join("\n", h);
        }
        return "Este dispositivo no tiene historial.";
    }
}
