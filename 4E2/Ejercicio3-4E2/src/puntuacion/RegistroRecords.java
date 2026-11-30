package puntuacion;

import java.util.ArrayList;
import java.util.List;

public class RegistroRecords implements ObservadorPuntuacion {
    private int puntuacionActual;
    private final List<String> historial;

    public RegistroRecords() {
        this.puntuacionActual = 0;
        this.historial = new ArrayList<>();
    }

    @Override
    public void actualizarPuntuacion(int puntuacion) {
        this.puntuacionActual = puntuacion;
        System.out.println("[REGISTRO DE RECORDS] Puntuación recibida: " + puntuacion);
    }

    public void finalizarNivel(int nivel) {
        String record = "Nivel " + nivel + " - Puntuación: " + puntuacionActual;
        historial.add(record);

        System.out.println("\n[REGISTRO DE RECORDS] Nivel finalizado.");
        System.out.println("Record guardado: " + record);
    }

    public void mostrarHistorial() {
        System.out.println("\n========== HISTORIAL DE RECORDS ==========");

        if (historial.isEmpty()) {
            System.out.println("Todavía no hay records registrados.");
            return;
        }

        for (String record : historial) {
            System.out.println(record);
        }

        System.out.println("==========================================");
    }
}