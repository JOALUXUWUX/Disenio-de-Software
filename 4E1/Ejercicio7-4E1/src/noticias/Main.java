package noticias;

public class Main {
    public static void main(String[] args) {
        SistemaPublicaciones sistema = new SistemaPublicaciones();

        Redactor redactor = new Redactor("Carlos", sistema);

        Usuario ana = new Usuario("Ana");
        Usuario lucas = new Usuario("Lucas");
        Usuario martin = new Usuario("Martin");

        System.out.println("===== REGISTRO DE SUSCRIPCIONES =====");

        ana.suscribirse(sistema, CategoriaNoticia.TECNOLOGIA);
        ana.suscribirse(sistema, CategoriaNoticia.ECONOMIA);

        lucas.suscribirse(sistema, CategoriaNoticia.DEPORTES);

        martin.suscribirse(sistema, CategoriaNoticia.TECNOLOGIA);

        ana.mostrarSuscripciones();
        lucas.mostrarSuscripciones();
        martin.mostrarSuscripciones();

        System.out.println("\n===== PRIMERAS PUBLICACIONES =====");

        redactor.publicar(
                "Nuevo avance en inteligencia artificial",
                "Una nueva tecnología promete mejorar los asistentes digitales.",
                CategoriaNoticia.TECNOLOGIA
        );

        redactor.publicar(
                "Argentina gana un importante encuentro",
                "La selección consiguió una nueva victoria en el torneo.",
                CategoriaNoticia.DEPORTES
        );

        redactor.publicar(
                "Cambios en el mercado financiero",
                "Se anunciaron nuevas medidas económicas.",
                CategoriaNoticia.ECONOMIA
        );

        System.out.println("\n===== CANCELACIÓN DE SUSCRIPCIÓN =====");

        ana.cancelarSuscripcion(sistema, CategoriaNoticia.TECNOLOGIA);

        System.out.println("\n===== NUEVA PUBLICACIÓN =====");

        redactor.publicar(
                "Nuevos dispositivos tecnológicos",
                "Se presentaron dispositivos con características innovadoras.",
                CategoriaNoticia.TECNOLOGIA
        );

        System.out.println("\n===== FIN DE LA SIMULACIÓN =====");
    }
}