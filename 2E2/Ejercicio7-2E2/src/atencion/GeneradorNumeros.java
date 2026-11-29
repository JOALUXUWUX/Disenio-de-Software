
package atencion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GeneradorNumeros {
    private static GeneradorNumeros instancia;
    private int ultimoNumero;
    private final List<RegistroAtencion> historial;

    private GeneradorNumeros() {
        ultimoNumero = 0;
        historial = new ArrayList<>();
        System.out.println("Generador central creado.");
    }

    public static synchronized GeneradorNumeros getInstancia() {
        if (instancia == null) {
            instancia = new GeneradorNumeros();
        }
        return instancia;
    }

    public int generarNumero(String terminal) {
        ultimoNumero++;
        RegistroAtencion registro = new RegistroAtencion(ultimoNumero, terminal);
        historial.add(registro);
        return ultimoNumero;
    }

    public int getUltimoNumero() {
        return ultimoNumero;
    }

    public List<RegistroAtencion> getHistorial() {
        return Collections.unmodifiableList(new ArrayList<>(historial));
    }

    public void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL DE ATENCION ---");
        for (RegistroAtencion registro : historial) {
            System.out.println(registro);
        }
    }
}
