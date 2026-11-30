package monitoreo;

public class Main {
    public static void main(String[] args) {
        try (BusEventos bus = new BusEventos(4)) {

            NodoMonitoreo nodo1 = new NodoMonitoreo("Servidor-01", bus);
            NodoMonitoreo nodo2 = new NodoMonitoreo("Servidor-02", bus);

            ServicioContingencia contingencia =
                    new ServicioContingencia("Contingencia-General");

            ServicioRegistro registro =
                    new ServicioRegistro("Registro-Central");

            // Suscripciones por categoría.
            bus.suscribir(TipoAlerta.CPU, contingencia);
            bus.suscribir(TipoAlerta.MEMORIA, contingencia);
            bus.suscribir(TipoAlerta.DISCO, contingencia);

            bus.suscribir(TipoAlerta.CPU, registro);
            bus.suscribir(TipoAlerta.MEMORIA, registro);
            bus.suscribir(TipoAlerta.DISCO, registro);

            // Observador que simula un fallo.
            ObservadorAlerta observadorDefectuoso = evento -> {
                throw new RuntimeException("Fallo simulado en el servicio.");
            };

            bus.suscribir(TipoAlerta.CPU, observadorDefectuoso);

            System.out.println("===== MONITOREO DE SERVIDORES =====");

            // Publicación de incidencias.
            nodo1.detectarIncidencia(
                    TipoAlerta.CPU,
                    4,
                    "Uso de CPU al 90%."
            );

            nodo2.detectarIncidencia(
                    TipoAlerta.MEMORIA,
                    5,
                    "Memoria disponible insuficiente."
            );

            nodo1.detectarIncidencia(
                    TipoAlerta.DISCO,
                    3,
                    "Se detectaron errores en una unidad de almacenamiento."
            );

            // Eliminación dinámica de una suscripción.
            System.out.println("\n===== MODIFICANDO SUSCRIPCIONES =====");
            bus.cancelarSuscripcion(TipoAlerta.CPU, observadorDefectuoso);

            nodo2.detectarIncidencia(
                    TipoAlerta.CPU,
                    2,
                    "Uso de CPU al 70%."
            );

            // Se espera a que terminen las notificaciones antes de mostrar el resumen.
            // close() se ejecutará al salir del try-with-resources.
        }

        System.out.println("\n===== FIN DEL MONITOREO =====");
    }
}