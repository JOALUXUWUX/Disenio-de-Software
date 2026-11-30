package streaming;

public class Usuario implements ObservadorVideo {
    private final String nombre;
    private final String idUsuario;
    private final GestorCanales gestor;

    public Usuario(String idUsuario, String nombre, GestorCanales gestor) {
        if (idUsuario == null || idUsuario.isBlank()
                || nombre == null || nombre.isBlank()
                || gestor == null) {
            throw new IllegalArgumentException("Los datos del usuario son obligatorios.");
        }

        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.gestor = gestor;
    }

    public void suscribirse(String idCanal) {
        gestor.suscribirUsuario(idCanal, this);
    }

    public void cancelarSuscripcion(String idCanal) {
        gestor.cancelarSuscripcion(idCanal, this);
    }

    @Override
    public void recibirNotificacion(Video video) {
        System.out.println("\n[NOTIFICACION PARA " + nombre.toUpperCase() + "]");
        System.out.println("¡Un canal que sigues publicó un nuevo video!");
        System.out.println(video);
    }

    public String getNombre() {
        return nombre;
    }

    public String getIdUsuario() {
        return idUsuario;
    }
}