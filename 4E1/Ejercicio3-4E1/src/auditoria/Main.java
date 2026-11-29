package auditoria;

public class Main {

    public static void main(String[] args) {

        SistemaEmpleados sistema = new SistemaEmpleados();

        AuditorConsola auditorConsola = new AuditorConsola();
        AuditorArchivo auditorArchivo = new AuditorArchivo();

        sistema.registrarObservador(auditorConsola);
        sistema.registrarObservador(auditorArchivo);

        System.out.println("=== SISTEMA DE AUDITORÍA DE EMPLEADOS ===");

        System.out.println("\n--- Registrar empleados ---");
        sistema.agregarEmpleado(
                new Empleado(1, "Carlos Pérez", "Desarrollador")
        );

        sistema.agregarEmpleado(
                new Empleado(2, "María Gómez", "Administrativa")
        );

        System.out.println("\n--- Modificar empleado ---");
        sistema.modificarEmpleado(
                1,
                "Carlos Pérez",
                "Analista de Sistemas"
        );

        System.out.println("\n--- Eliminar auditor de consola ---");
        sistema.eliminarObservador(auditorConsola);

        System.out.println("\n--- Modificar empleado sin auditor de consola ---");
        sistema.modificarEmpleado(
                2,
                "María Gómez",
                "Gerente"
        );

        System.out.println("\n--- Registrar nuevamente auditor de consola ---");
        sistema.registrarObservador(auditorConsola);

        System.out.println("\n--- Dar de baja a un empleado ---");
        sistema.eliminarEmpleado(1);

        System.out.println("\n=== FIN DE LA SIMULACIÓN ===");
    }
}