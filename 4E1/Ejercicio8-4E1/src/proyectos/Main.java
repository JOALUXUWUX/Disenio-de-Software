package proyectos;

public class Main {
    public static void main(String[] args) {
        Tarea tarea = new Tarea("Diseñar la interfaz del sistema");

        NotificadorCorreo notificador = new NotificadorCorreo("equipo@proyecto.com");
        EstadisticasProyecto estadisticas = new EstadisticasProyecto();

        tarea.registrarObservador(notificador);
        tarea.registrarObservador(estadisticas);

        System.out.println("===== GESTOR DE PROYECTOS =====");
        System.out.println("Tarea: " + tarea.getNombre());
        System.out.println("Estado inicial: " + tarea.getEstado());

        tarea.cambiarEstado(EstadoTarea.EN_PROGRESO);
        tarea.cambiarEstado(EstadoTarea.COMPLETADA);

        System.out.println("\n===== ELIMINANDO OBSERVADOR =====");
        tarea.eliminarObservador(notificador);

        tarea.cambiarEstado(EstadoTarea.PENDIENTE);

        System.out.println("\n===== ESTADO FINAL =====");
        System.out.println("Tarea: " + tarea.getNombre());
        System.out.println("Estado actual: " + tarea.getEstado());

        System.out.println("\n===== ESTADÍSTICAS FINALES =====");
        estadisticas.mostrarEstadisticas();
    }
}