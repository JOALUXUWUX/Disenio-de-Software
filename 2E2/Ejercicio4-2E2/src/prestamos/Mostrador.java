
package prestamos;

import java.util.List;

public class Mostrador {
    private final String nombre;
    private final AdministradorPrestamos administrador;

    public Mostrador(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del mostrador no puede estar vacio.");
        }

        this.nombre = nombre;
        administrador = AdministradorPrestamos.getInstancia();
    }

    public void prestarEjemplar(String idEjemplar, String socio) {
        System.out.println("\n[" + nombre + "] Solicitud de prestamo:");
        administrador.registrarPrestamo(idEjemplar, socio);
    }

    public void devolverEjemplar(String idEjemplar) {
        System.out.println("\n[" + nombre + "] Solicitud de devolucion:");
        administrador.registrarDevolucion(idEjemplar);
    }

    public void consultarPrestamosSocio(String socio) {
        System.out.println("\n[" + nombre + "] Prestamos activos de " + socio + ":");

        List<Prestamo> prestamos = administrador.consultarPrestamosPorSocio(socio);

        if (prestamos.isEmpty()) {
            System.out.println("El socio no tiene prestamos activos.");
            return;
        }

        for (Prestamo prestamo : prestamos) {
            System.out.println(prestamo);
        }
    }

    public void mostrarTodosLosPrestamos() {
        System.out.println("\n[" + nombre + "] Todos los prestamos activos:");

        List<Prestamo> prestamos = administrador.obtenerPrestamosActivos();

        if (prestamos.isEmpty()) {
            System.out.println("No hay prestamos activos.");
            return;
        }

        for (Prestamo prestamo : prestamos) {
            System.out.println(prestamo);
        }
    }
}
