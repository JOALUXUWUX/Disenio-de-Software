package interfaz;

public class CampoTextoOscuro implements ComponenteUI {
    private String texto = "";

    @Override
    public void renderizar() {
        System.out.println("[CAMPO OSCURO] Fondo gris oscuro y texto claro.");
    }

    @Override
    public void interactuar(String entrada) {
        texto = entrada;
        System.out.println("Texto ingresado: " + texto);
    }
}