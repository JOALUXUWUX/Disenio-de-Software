package interfaz;

public class BotonOscuro implements ComponenteUI {
    @Override
    public void renderizar() {
        System.out.println("[BOTÓN OSCURO] Fondo negro, texto blanco y bordes definidos.");
    }

    @Override
    public void interactuar(String entrada) {
        System.out.println("Evento: Se presionó el botón oscuro.");
    }
}