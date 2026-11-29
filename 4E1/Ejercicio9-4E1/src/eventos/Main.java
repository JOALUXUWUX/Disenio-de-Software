package eventos;

public class Main {
    public static void main(String[] args) {
        try (BusEventos bus = new BusEventos()) {

            ServicioUsuarios usuarios = new ServicioUsuarios(bus);
            ServicioPagos pagos = new ServicioPagos(bus);

            ServicioNotificaciones notificaciones = new ServicioNotificaciones();
            ServicioAuditoria auditoria = new ServicioAuditoria();

            System.out.println("===== MOTOR DE EVENTOS =====");

            // Suscripciones para usuarios registrados.
            bus.suscribir("UsuarioRegistrado", notificaciones);
            bus.suscribir("UsuarioRegistrado", auditoria);

            // Suscripciones para pagos aprobados.
            bus.suscribir("PagoAprobado", notificaciones);
            bus.suscribir("PagoAprobado", auditoria);

            // Observador de prueba que genera una excepción.
            ObservadorEvento observadorDefectuoso = evento -> {
                throw new RuntimeException("Fallo simulado del observador.");
            };

            bus.suscribir("UsuarioRegistrado", observadorDefectuoso);

            System.out.println("\n===== REGISTRO DE USUARIO =====");

            usuarios.registrarUsuario(
                    1,
                    "Juan Pérez",
                    "juan@gmail.com"
            );

            System.out.println("\n===== APROBACIÓN DE PAGO =====");

            pagos.aprobarPago(
                    101,
                    1,
                    15000.50
            );

            System.out.println("\n===== CANCELACIÓN DE SUSCRIPCIÓN =====");

            bus.cancelarSuscripcion("UsuarioRegistrado", observadorDefectuoso);

            System.out.println("\n===== NUEVO REGISTRO =====");

            usuarios.registrarUsuario(
                    2,
                    "María Gómez",
                    "maria@gmail.com"
            );

            System.out.println("\n===== FIN DE LAS PUBLICACIONES =====");
        }

        System.out.println("Aplicación finalizada.");
    }
}