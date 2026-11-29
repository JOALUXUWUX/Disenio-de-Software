package interfaz;

public class BotonMinimalista implements ComponenteUI {
    @Override
    public void renderizar() {
        System.out.println("[BOTÓN MINIMALISTA] Fondo claro, diseño simple y bordes suaves.");
    }

    @Override
    public void interactuar(String entrada) {
        System.out.println("Evento: Se presionó el botón minimalista.");
    }
}