package interfaz;

public class EtiquetaMovil implements Etiqueta {
    private final int ancho;
    private final int alto;
    private final int tamanoTexto;
    private String texto;

    public EtiquetaMovil() {
        this.ancho = 280;
        this.alto = 45;
        this.tamanoTexto = 18;
        this.texto = "Etiqueta movil";
    }

    @Override
    public void renderizar() {
        System.out.println("Etiqueta movil");
        System.out.println("Texto: " + texto);
        System.out.println("Dimensiones: " + ancho + "x" + alto + " px");
        System.out.println("Tamano de texto: " + tamanoTexto + " px");
    }

    @Override
    public void setTexto(String texto) {
        this.texto = texto;
    }

    @Override
    public String getTexto() {
        return texto;
    }
}