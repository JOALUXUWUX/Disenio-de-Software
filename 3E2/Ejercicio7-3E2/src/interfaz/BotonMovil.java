package interfaz;

public class BotonMovil implements Boton {
    private final int ancho;
    private final int alto;

    public BotonMovil() {
        this.ancho = 280;
        this.alto = 55;
    }

    @Override
    public void renderizar() {
        System.out.println("Boton movil");
        System.out.println("Dimensiones: " + ancho + "x" + alto + " px");
        System.out.println("Estilo: rectangular con mayor area tactil");
    }

    @Override
    public void hacerClic() {
        System.out.println("Evento: toque detectado en el boton movil.");
    }
}