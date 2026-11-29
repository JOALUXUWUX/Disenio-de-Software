package hardware;

public class ControladorDispositivo {
    private boolean disponible;
    private String estado;

    private ControladorDispositivo() {
        disponible = true;
        estado = "En espera";
        System.out.println("Controlador de hardware inicializado.");
    }

    private static class Instancia {
        private static final ControladorDispositivo INSTANCE = new ControladorDispositivo();
    }

    public static ControladorDispositivo getInstance() {
        return Instancia.INSTANCE;
    }

    public synchronized void enviarComando(String comando) {
        if (!disponible) {
            System.out.println("Error: el dispositivo no esta disponible.");
            return;
        }

        disponible = false;
        estado = "Procesando comando: " + comando;
        System.out.println("Enviando comando al dispositivo: " + comando);

        estado = "En espera";
        disponible = true;
        System.out.println("Comando procesado correctamente.");
    }

    public synchronized void leerEstado() {
        System.out.println("Estado operacional: " + estado);
    }

    public synchronized boolean estaDisponible() {
        return disponible;
    }

    public synchronized void establecerDisponibilidad(boolean disponibilidad) {
        disponible = disponibilidad;
        estado = disponibilidad ? "En espera" : "Ocupado";
        System.out.println("Disponibilidad actualizada: " + estado);
    }
}