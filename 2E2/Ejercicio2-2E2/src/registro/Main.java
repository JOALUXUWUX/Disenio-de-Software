
package registro;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== REGISTRO DE ACTIVIDADES DE LA BIBLIOTECA ===");

        ModuloPrestamos prestamos = new ModuloPrestamos();
        ModuloDevoluciones devoluciones = new ModuloDevoluciones();
        ModuloAtencionSocios atencion = new ModuloAtencionSocios();

        System.out.println("\n--- REGISTRANDO ACTIVIDADES ---");

        prestamos.registrarPrestamo("Juan Perez", "El Principito");
        atencion.registrarAtencion("Maria Gomez", "Actualizacion de datos");
        devoluciones.registrarDevolucion("Juan Perez", "El Principito");
        prestamos.registrarPrestamo("Carlos Lopez", "Don Quijote");
        atencion.registrarAtencion("Ana Torres", "Consulta de membresia");

        RegistroActividades registro = RegistroActividades.getInstancia();

        System.out.println("\n--- HISTORIAL COMPLETO ---");

        List<Evento> historial = registro.obtenerHistorialCompleto();

        for (Evento evento : historial) {
            System.out.println(evento);
        }

        System.out.println("\n--- FILTRO POR SECTOR: PRESTAMOS ---");

        List<Evento> prestamosFiltrados = registro.filtrarPorSector("Prestamos");

        for (Evento evento : prestamosFiltrados) {
            System.out.println(evento);
        }

        System.out.println("\n--- CANTIDAD TOTAL DE EVENTOS ---");
        System.out.println("Total: " + registro.obtenerCantidadEventos());

        System.out.println("\n--- COMPROBACION SINGLETON ---");

        boolean mismaInstancia =
                RegistroActividades.getInstancia() ==
                        RegistroActividades.getInstancia();

        System.out.println("¿Se utiliza la misma instancia? " + mismaInstancia);

        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
