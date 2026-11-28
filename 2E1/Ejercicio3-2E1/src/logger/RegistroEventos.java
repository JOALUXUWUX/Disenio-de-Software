package logger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroEventos {
    private static final String NOMBRE_APLICACION = "RegistroEventos";
    private static final String ARCHIVO = "eventos.log";
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private RegistroEventos() {}

    private static class Instancia {
        private static final RegistroEventos INSTANCE = new RegistroEventos();
    }

    public static RegistroEventos getInstance() {
        return Instancia.INSTANCE;
    }

    public synchronized void registrar(String nivel, String mensaje) {
        if (!nivel.equals("INFO") && !nivel.equals("WARNING") && !nivel.equals("ERROR")) {
            System.out.println("Nivel de severidad no valido.");
            return;
        }

        String linea = "[" + LocalDateTime.now().format(FORMATO) + "] [" + nivel + "] [" + NOMBRE_APLICACION + "] " + mensaje;

        try (PrintWriter salida = new PrintWriter(new FileWriter(ARCHIVO, true))) {
            salida.println(linea);
            System.out.println(linea);
        } catch (IOException e) {
            System.out.println("Error al escribir el registro: " + e.getMessage());
        }
    }

    public void info(String mensaje) {
        registrar("INFO", mensaje);
    }

    public void warning(String mensaje) {
        registrar("WARNING", mensaje);
    }

    public void error(String mensaje) {
        registrar("ERROR", mensaje);
    }
}