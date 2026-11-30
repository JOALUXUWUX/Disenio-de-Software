package precios;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        CatalogoProductos catalogo = new CatalogoProductos();

        System.out.println("===== SISTEMA DE ALERTAS DE PRECIOS =====");

        // Crear productos.
        Producto auriculares = new Producto(
                "P001",
                "Auriculares",
                new BigDecimal("100000")
        );

        Producto teclado = new Producto(
                "P002",
                "Teclado Mecánico",
                new BigDecimal("80000")
        );

        catalogo.agregarProducto(auriculares);
        catalogo.agregarProducto(teclado);

        // Crear canales de notificación.
        NotificadorCorreo correoAna = new NotificadorCorreo("ana@email.com");
        PanelNotificacionesWeb panelAna = new PanelNotificacionesWeb("Ana");

        NotificadorCorreo correoLucas = new NotificadorCorreo("lucas@email.com");
        PanelNotificacionesWeb panelLucas = new PanelNotificacionesWeb("Lucas");

        // Ana se suscribe a los auriculares.
        catalogo.registrarObservador("P001", correoAna);
        catalogo.registrarObservador("P001", panelAna);

        // Lucas se suscribe al teclado.
        catalogo.registrarObservador("P002", correoLucas);
        catalogo.registrarObservador("P002", panelLucas);

        catalogo.mostrarProductos();

        // Primer cambio: bajan los auriculares.
        System.out.println("\n--- ACTUALIZACIÓN 1 ---");
        catalogo.actualizarPrecio("P001", new BigDecimal("80000"));

        // Segundo cambio: aumenta el precio del teclado.
        System.out.println("\n--- ACTUALIZACIÓN 2 ---");
        catalogo.actualizarPrecio("P002", new BigDecimal("90000"));

        // Tercer cambio: baja el precio del teclado.
        System.out.println("\n--- ACTUALIZACIÓN 3 ---");
        catalogo.actualizarPrecio("P002", new BigDecimal("60000"));

        // Ana deja de recibir alertas de los auriculares.
        System.out.println("\n--- CANCELACIÓN DE SUSCRIPCIÓN ---");
        catalogo.eliminarObservador("P001", panelAna);

        // Nuevo descuento en auriculares: solamente recibe el correo de Ana.
        System.out.println("\n--- ACTUALIZACIÓN 4 ---");
        catalogo.actualizarPrecio("P001", new BigDecimal("70000"));

        catalogo.mostrarProductos();

        System.out.println("\n===== FIN DEL SISTEMA =====");
    }
}