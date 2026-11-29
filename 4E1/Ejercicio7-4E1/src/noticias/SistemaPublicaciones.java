package noticias;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Map;
import java.util.List;

public class SistemaPublicaciones {
    private final Map<CategoriaNoticia, CopyOnWriteArrayList<ObservadorNoticia>> suscriptores;

    public SistemaPublicaciones() {
        suscriptores = new ConcurrentHashMap<>();

        for (CategoriaNoticia categoria : CategoriaNoticia.values()) {
            suscriptores.put(categoria, new CopyOnWriteArrayList<>());
        }
    }

    public void suscribir(CategoriaNoticia categoria, ObservadorNoticia observador) {
        if (categoria == null || observador == null) {
            throw new IllegalArgumentException("La categoría y el usuario son obligatorios.");
        }

        suscriptores.get(categoria).addIfAbsent(observador);
        System.out.println("Suscripción registrada en " + categoria + ".");
    }

    public void cancelarSuscripcion(CategoriaNoticia categoria, ObservadorNoticia observador) {
        if (categoria == null || observador == null) {
            throw new IllegalArgumentException("La categoría y el usuario son obligatorios.");
        }

        boolean eliminado = suscriptores.get(categoria).remove(observador);

        if (eliminado) {
            System.out.println("Suscripción cancelada en " + categoria + ".");
        } else {
            System.out.println("El usuario no estaba suscrito a " + categoria + ".");
        }
    }

    public void publicarNoticia(Noticia noticia) {
        if (noticia == null) {
            throw new IllegalArgumentException("La noticia no puede ser nula.");
        }

        CategoriaNoticia categoria = noticia.getCategoria();
        List<ObservadorNoticia> destinatarios = suscriptores.get(categoria);

        System.out.println("\n==================================");
        System.out.println("NUEVA NOTICIA PUBLICADA");
        System.out.println("Categoría: " + categoria);
        System.out.println("Título: " + noticia.getTitulo());
        System.out.println("==================================");

        if (destinatarios.isEmpty()) {
            System.out.println("No hay usuarios suscritos a esta categoría.");
            return;
        }

        for (ObservadorNoticia observador : destinatarios) {
            observador.recibirNoticia(noticia);
        }
    }
}