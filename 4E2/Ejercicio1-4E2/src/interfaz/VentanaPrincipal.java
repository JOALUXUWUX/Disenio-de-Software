package interfaz;

public class VentanaPrincipal implements OyenteBoton {
    private final String nombre;

    public VentanaPrincipal(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void alHacerClic() {
        System.out.println(nombre + ": se recibió la notificación del botón.");
        System.out.println(nombre + ": ejecutando la acción correspondiente.");
    }
}