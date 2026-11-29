package reproductor;

public class VentanaMiniatura implements ObservadorReproductor {

    @Override
    public void actualizar(String tituloCancion, EstadoReproduccion estado) {
        System.out.println("\n[Ventana miniatura]");
        System.out.println("Canción: " + tituloCancion);
        System.out.println("Estado: " + estado);
    }
}