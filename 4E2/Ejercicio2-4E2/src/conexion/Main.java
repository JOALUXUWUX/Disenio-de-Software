package conexion;

public class Main {
    public static void main(String[] args) {
        // Crear el monitor con estado inicial conectado.
        MonitorRed monitor = new MonitorRed(EstadoConexion.CONECTADO);

        // Crear los componentes observadores.
        IconoConexion icono = new IconoConexion();
        BarraEstado barra = new BarraEstado();

        // Registrar los observadores.
        monitor.agregarObservador(icono);
        monitor.agregarObservador(barra);

        // Simular cambios en el estado de la conexión.
        System.out.println("=== CONEXIÓN DESCONECTADA ===");
        monitor.cambiarEstado(EstadoConexion.DESCONECTADO);

        System.out.println("\n=== CONEXIÓN INTERMITENTE ===");
        monitor.cambiarEstado(EstadoConexion.INTERMITENTE);

        System.out.println("\n=== CONEXIÓN RESTABLECIDA ===");
        monitor.cambiarEstado(EstadoConexion.CONECTADO);

        // Eliminar un observador.
        monitor.eliminarObservador(icono);

        System.out.println("\n=== NUEVO CAMBIO DE CONEXIÓN ===");
        monitor.cambiarEstado(EstadoConexion.DESCONECTADO);
    }
}