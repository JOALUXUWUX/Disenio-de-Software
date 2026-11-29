package reproductor;

public class WidgetPrincipal implements ObservadorReproductor {

    @Override
    public void actualizar(String tituloCancion, EstadoReproduccion estado) {
        System.out.println("\n[Widget de pantalla principal]");
        System.out.println("Canción: " + tituloCancion);
        System.out.println("Estado: " + estado);
    }
}