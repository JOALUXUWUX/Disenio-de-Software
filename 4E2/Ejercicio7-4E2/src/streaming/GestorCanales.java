package streaming;

import java.time.LocalDateTime;
import java.util.concurrent.ConcurrentHashMap;

public class GestorCanales {
    private final ConcurrentHashMap<String, Canal> canales;

    public GestorCanales() {
        canales = new ConcurrentHashMap<>();
    }

    public void registrarCanal(Canal canal) {
        if (canal == null) {
            throw new IllegalArgumentException("El canal no puede ser nulo.");
        }

        Canal existente = canales.putIfAbsent(canal.getId(), canal);

        if (existente != null) {
            throw new IllegalArgumentException("El identificador del canal ya existe.");
        }

        System.out.println("[GESTOR] Canal registrado: " + canal.getNombre());
    }

    public void suscribirUsuario(String idCanal, ObservadorVideo usuario) {
        Canal canal = obtenerCanal(idCanal);
        canal.agregarSeguidor(usuario);

        System.out.println("[GESTOR] Usuario suscrito al canal: "
                + canal.getNombre());
    }

    public void cancelarSuscripcion(String idCanal, ObservadorVideo usuario) {
        Canal canal = obtenerCanal(idCanal);
        canal.eliminarSeguidor(usuario);

        System.out.println("[GESTOR] Suscripción cancelada en: "
                + canal.getNombre());
    }

    public void publicarVideo(String idCanal, String titulo, String descripcion) {
        Canal canal = obtenerCanal(idCanal);

        Video video = new Video(
                idCanal,
                titulo,
                descripcion,
                LocalDateTime.now()
        );

        System.out.println("\n[GESTOR] Nuevo video publicado en "
                + canal.getNombre());

        canal.notificarSeguidores(video);
    }

    public Canal obtenerCanal(String idCanal) {
        Canal canal = canales.get(idCanal);

        if (canal == null) {
            throw new IllegalArgumentException(
                    "No existe un canal con el identificador: " + idCanal
            );
        }

        return canal;
    }

    public void mostrarCanales() {
        System.out.println("\n===== CANALES REGISTRADOS =====");

        canales.values().stream()
                .sorted((a, b) -> a.getId().compareTo(b.getId()))
                .forEach(canal -> System.out.println(
                        canal.getId() + " | " + canal.getNombre()
                                + " | Creador: " + canal.getCreador()
                                + " | Seguidores: " + canal.getCantidadSeguidores()
                ));
    }
}