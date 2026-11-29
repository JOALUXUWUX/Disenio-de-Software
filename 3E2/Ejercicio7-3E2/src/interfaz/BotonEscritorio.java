package interfaz;

public class BotonEscritorio implements Boton {
    private final int ancho;
    private final int alto;

    public BotonEscritorio() {
        this.ancho = 140;
        this.alto = 40;
    }

    @Override
    public void renderizar() {
        System.out.println("Boton de escritorio");
        System.out.println("Dimensiones: " + ancho + "x" + alto + " px");
        System.out.println("Estilo: rectangular");
    }

    @Override
    public void hacerClic() {
        System.out.println("Evento: clic detectado en el boton de escritorio.");
    }
}