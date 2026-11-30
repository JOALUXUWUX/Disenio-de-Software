package streaming;

public class Main {
    public static void main(String[] args) {
        GestorCanales gestor = new GestorCanales();

        // Crear canales.
        Canal canalTecnologia = new Canal(
                "CH001", "Tecnología", "Carlos"
        );

        Canal canalVideojuegos = new Canal(
                "CH002", "Videojuegos", "Marcos"
        );

        Canal canalCocina = new Canal(
                "CH003", "Cocina", "Lucía"
        );

        // Registrar canales en el gestor.
        gestor.registrarCanal(canalTecnologia);
        gestor.registrarCanal(canalVideojuegos);
        gestor.registrarCanal(canalCocina);

        // Crear creadores de contenido.
        CreadorContenido creadorTecnologia =
                new CreadorContenido("Carlos", "CH001", gestor);

        CreadorContenido creadorVideojuegos =
                new CreadorContenido("Marcos", "CH002", gestor);

        CreadorContenido creadorCocina =
                new CreadorContenido("Lucía", "CH003", gestor);

        // Crear usuarios.
        Usuario ana = new Usuario("U001", "Ana", gestor);
        Usuario lucas = new Usuario("U002", "Lucas", gestor);
        Usuario martin = new Usuario("U003", "Martín", gestor);

        System.out.println("\n===== SUSCRIPCIONES =====");

        // Ana se suscribe a Tecnología y Videojuegos.
        ana.suscribirse("CH001");
        ana.suscribirse("CH002");

        // Lucas se suscribe a Videojuegos.
        lucas.suscribirse("CH002");

        // Martín se suscribe a Cocina.
        martin.suscribirse("CH003");

        gestor.mostrarCanales();

        // Publicaciones de los creadores.
        System.out.println("\n===== PUBLICACIONES =====");

        creadorVideojuegos.publicarVideo(
                "Nuevo juego de aventuras",
                "Primeras impresiones del nuevo lanzamiento."
        );

        creadorTecnologia.publicarVideo(
                "Novedades tecnológicas",
                "Repasamos los últimos avances tecnológicos."
        );

        creadorCocina.publicarVideo(
                "Receta de pizza casera",
                "Aprende a preparar una pizza desde cero."
        );

        // Cancelar una suscripción.
        System.out.println("\n===== CANCELAR SUSCRIPCION =====");

        ana.cancelarSuscripcion("CH002");

        // Nueva publicación en Videojuegos.
        creadorVideojuegos.publicarVideo(
                "Actualización del videojuego",
                "Nuevas características y mejoras."
        );

        System.out.println("\n===== FIN DE LA SIMULACION =====");
    }
}