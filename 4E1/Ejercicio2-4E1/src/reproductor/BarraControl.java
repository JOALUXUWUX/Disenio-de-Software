package reproductor;

public class BarraControl implements ObservadorReproductor {

    @Override
    public void actualizar(String tituloCancion, EstadoReproduccion estado) {
        System.out.println("\n[Barra de control]");
        System.out.println("Canción: " + tituloCancion);
        System.out.println("Estado: " + estado);
    }
}