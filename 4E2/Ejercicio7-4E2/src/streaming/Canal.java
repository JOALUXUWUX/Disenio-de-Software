package streaming;

import java.util.concurrent.CopyOnWriteArrayList;

public class Canal {
    private final String id;
    private final String nombre;
    private final String creador;
    private final CopyOnWriteArrayList<ObservadorVideo> seguidores;

    public Canal(String id, String nombre, String creador) {
        if (id == null || id.isBlank()
                || nombre == null || nombre.isBlank()
                || creador == null || creador.isBlank()) {
            throw new IllegalArgumentException("Los datos del canal son obligatorios.");
        }

        this.id = id;
        this.nombre = nombre;
        this.creador = creador;
        this.seguidores = new CopyOnWriteArrayList<>();
    }

    public void agregarSeguidor(ObservadorVideo observador) {
        if (observador != null) {
            seguidores.addIfAbsent(observador);
        }
    }

    public void eliminarSeguidor(ObservadorVideo observador) {
        seguidores.remove(observador);
    }

    public void notificarSeguidores(Video video) {
        for (ObservadorVideo seguidor : seguidores) {
            try {
                seguidor.recibirNotificacion(video);
            } catch (RuntimeException e) {
                System.out.println("[CANAL] Error al notificar a un seguidor: "
                        + e.getMessage());
            }
        }
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCreador() {
        return creador;
    }

    public int getCantidadSeguidores() {
        return seguidores.size();
    }
}