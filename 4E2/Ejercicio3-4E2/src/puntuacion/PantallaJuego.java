package puntuacion;

public class PantallaJuego implements ObservadorPuntuacion {
    @Override
    public void actualizarPuntuacion(int puntuacion) {
        System.out.println("[PANTALLA DEL JUEGO] Puntuación actual: " + puntuacion);
    }
}