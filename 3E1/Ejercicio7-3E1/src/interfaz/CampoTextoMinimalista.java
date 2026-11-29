package interfaz;

public class CampoTextoMinimalista implements ComponenteUI {
    private String texto = "";

    @Override
    public void renderizar() {
        System.out.println("[CAMPO MINIMALISTA] Fondo blanco y diseño sencillo.");
    }

    @Override
    public void interactuar(String entrada) {
        texto = entrada;
        System.out.println("Texto ingresado: " + texto);
    }
}