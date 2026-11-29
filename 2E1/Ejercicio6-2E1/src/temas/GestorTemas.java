package temas;

public class GestorTemas {
    private String temaActual;
    private String colorFondo;
    private String colorTexto;

    private GestorTemas() {
        temaActual = "Claro";
        actualizarColores();
        System.out.println("Gestor de temas inicializado.");
    }

    private static class Instancia {
        private static final GestorTemas INSTANCE = new GestorTemas();
    }

    public static GestorTemas getInstance() {
        return Instancia.INSTANCE;
    }

    public synchronized void cambiarTema() {
        if (temaActual.equals("Claro")) {
            establecerTema("Oscuro");
        } else {
            establecerTema("Claro");
        }
    }

    public synchronized void establecerTema(String tema) {
        if (!tema.equalsIgnoreCase("Claro") && !tema.equalsIgnoreCase("Oscuro")) {
            System.out.println("Error: tema no valido.");
            return;
        }

        temaActual = tema.equalsIgnoreCase("Claro") ? "Claro" : "Oscuro";
        actualizarColores();

        System.out.println("Tema cambiado a: " + temaActual);
    }

    private void actualizarColores() {
        if (temaActual.equals("Claro")) {
            colorFondo = "Blanco";
            colorTexto = "Negro";
        } else {
            colorFondo = "Gris oscuro";
            colorTexto = "Blanco";
        }
    }

    public synchronized String obtenerTema() {
        return temaActual;
    }

    public synchronized String obtenerColorFondo() {
        return colorFondo;
    }

    public synchronized String obtenerColorTexto() {
        return colorTexto;
    }

    public synchronized void mostrarConfiguracion() {
        System.out.println("Tema actual: " + temaActual);
        System.out.println("Color de fondo: " + colorFondo);
        System.out.println("Color de texto: " + colorTexto);
    }
}