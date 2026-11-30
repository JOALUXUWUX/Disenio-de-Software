package streaming;

public class CreadorContenido {
    private final String nombre;
    private final String idCanal;
    private final GestorCanales gestor;

    public CreadorContenido(String nombre, String idCanal, GestorCanales gestor) {
        if (nombre == null || nombre.isBlank()
                || idCanal == null || idCanal.isBlank()
                || gestor == null) {
            throw new IllegalArgumentException("Los datos del creador son obligatorios.");
        }

        this.nombre = nombre;
        this.idCanal = idCanal;
        this.gestor = gestor;
    }

    public void publicarVideo(String titulo, String descripcion) {
        System.out.println("\n[CREADOR] " + nombre + " está publicando un video.");
        gestor.publicarVideo(idCanal, titulo, descripcion);
    }

    public String getNombre() {
        return nombre;
    }
}