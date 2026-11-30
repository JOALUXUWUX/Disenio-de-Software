package interfaz;

public class Main {
    public static void main(String[] args) {
        Boton botonAceptar = new Boton("Aceptar");

        VentanaPrincipal ventana = new VentanaPrincipal("Ventana Principal");

        OyenteBoton notificador = () ->
                System.out.println("Notificador: se detectó un clic en Aceptar.");

        // Registrar los oyentes.
        botonAceptar.agregarOyente(ventana);
        botonAceptar.agregarOyente(notificador);

        // Primer clic: ambos oyentes reciben la notificación.
        System.out.println("=== PRIMER CLIC ===");
        botonAceptar.hacerClic();

        // Eliminar uno de los oyentes.
        botonAceptar.eliminarOyente(notificador);

        // Segundo clic: solamente la ventana recibe la notificación.
        System.out.println("\n=== SEGUNDO CLIC ===");
        botonAceptar.hacerClic();
    }
}