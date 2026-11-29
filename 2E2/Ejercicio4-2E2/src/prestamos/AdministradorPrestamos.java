
package prestamos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AdministradorPrestamos {
    private static AdministradorPrestamos instancia;

    private final List<Prestamo> prestamosActivos;

    private AdministradorPrestamos() {
        prestamosActivos = new ArrayList<>();
    }

    public static AdministradorPrestamos getInstancia() {
        if (instancia == null) {
            instancia = new AdministradorPrestamos();
        }
        return instancia;
    }

    public boolean registrarPrestamo(String idEjemplar, String socio) {
        if (idEjemplar == null || idEjemplar.isBlank() ||
                socio == null || socio.isBlank()) {
            throw new IllegalArgumentException("Los datos del prestamo no pueden estar vacios.");
        }

        for (Prestamo prestamo : prestamosActivos) {
            if (prestamo.getIdEjemplar().equalsIgnoreCase(idEjemplar)) {
                System.out.println("Error: el ejemplar " + idEjemplar + " ya se encuentra prestado.");
                return false;
            }
        }

        Prestamo nuevoPrestamo = new Prestamo(idEjemplar, socio);
        prestamosActivos.add(nuevoPrestamo);

        System.out.println("Prestamo registrado correctamente: " + idEjemplar);
        return true;
    }

    public boolean registrarDevolucion(String idEjemplar) {
        if (idEjemplar == null || idEjemplar.isBlank()) {
            throw new IllegalArgumentException("El identificador no puede estar vacio.");
        }

        for (int i = 0; i < prestamosActivos.size(); i++) {
            if (prestamosActivos.get(i).getIdEjemplar().equalsIgnoreCase(idEjemplar)) {
                prestamosActivos.remove(i);
                System.out.println("Devolucion registrada correctamente: " + idEjemplar);
                return true;
            }
        }

        System.out.println("Error: el ejemplar no tiene un prestamo activo.");
        return false;
    }

    public List<Prestamo> consultarPrestamosPorSocio(String socio) {
        if (socio == null || socio.isBlank()) {
            throw new IllegalArgumentException("El nombre del socio no puede estar vacio.");
        }

        List<Prestamo> resultado = new ArrayList<>();

        for (Prestamo prestamo : prestamosActivos) {
            if (prestamo.getSocio().equalsIgnoreCase(socio)) {
                resultado.add(prestamo);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public List<Prestamo> obtenerPrestamosActivos() {
        return Collections.unmodifiableList(new ArrayList<>(prestamosActivos));
    }
}
