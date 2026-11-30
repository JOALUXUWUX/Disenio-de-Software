package puntuacion;

public class Main {
    public static void main(String[] args) {
        MarcadorJugador marcador = new MarcadorJugador();

        PantallaJuego pantalla = new PantallaJuego();
        RegistroRecords records = new RegistroRecords();

        System.out.println("===== INICIO DEL VIDEOJUEGO =====");

        marcador.registrarObservador(pantalla);
        marcador.registrarObservador(records);

        System.out.println("\n--- NIVEL 1 ---");

        marcador.sumarPuntos(100); // Destruye un obstáculo.
        marcador.sumarPuntos(50);  // Recolecta un objeto.
        marcador.sumarPuntos(200); // Destruye otro obstáculo.

        records.finalizarNivel(1);

        System.out.println("\n--- NIVEL 2 ---");

        marcador.sumarPuntos(150); // Recolecta un objeto.
        marcador.sumarPuntos(300); // Destruye un obstáculo.

        // Se elimina temporalmente la pantalla como observador.
        marcador.eliminarObservador(pantalla);

        System.out.println("\n[MAIN] La pantalla dejó de recibir actualizaciones.");

        marcador.sumarPuntos(100);

        records.finalizarNivel(2);

        // Se vuelve a registrar la pantalla.
        marcador.registrarObservador(pantalla);

        System.out.println("\n[MAIN] La pantalla vuelve a recibir actualizaciones.");

        marcador.sumarPuntos(250);

        records.finalizarNivel(3);

        records.mostrarHistorial();

        System.out.println("\nPuntuación final del jugador: " + marcador.getPuntuacion());
        System.out.println("===== FIN DEL VIDEOJUEGO =====");
    }
}