package interfaz;

public class EtiquetaEscritorio implements Etiqueta {
    private final int ancho;
    private final int alto;
    private final int tamanoTexto;
    private String texto;

    public EtiquetaEscritorio() {
        this.ancho = 200;
        this.alto = 30;
        this.tamanoTexto = 14;
        this.texto = "Etiqueta de escritorio";
    }

    @Override
    public void renderizar() {
        System.out.println("Etiqueta de escritorio");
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