
package insumos;

public class Main {
    public static void main(String[] args) {
        SectorHospital deposito = new SectorHospital("Deposito");
        SectorHospital consultorios = new SectorHospital("Consultorios");
        SectorHospital laboratorio = new SectorHospital("Laboratorio");

        System.out.println("\n--- REGISTRO DE MOVIMIENTOS ---");

        // Entradas iniciales
        deposito.registrarEntrada("INS-001", 100);
        deposito.registrarEntrada("INS-002", 50);

        // Movimientos de los distintos sectores
        consultorios.registrarSalida("INS-001", 20);
        laboratorio.registrarSalida("INS-001", 15);
        consultorios.registrarSalida("INS-002", 10);
        deposito.registrarEntrada("INS-001", 10);
        laboratorio.registrarEntrada("INS-002", 5);

        // Consulta de saldos
        System.out.println("\n--- SALDOS DISPONIBLES ---");
        consultorios.consultarSaldo("INS-001");
        laboratorio.consultarSaldo("INS-002");

        // Intento de salida con stock insuficiente
        System.out.println("\n--- PRUEBA DE VALIDACION ---");
        try {
            laboratorio.registrarSalida("INS-001", 200);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Historial completo
        RegistroInsumos registro = RegistroInsumos.getInstancia();
        registro.mostrarHistorial();

        // Filtros
        System.out.println("\n--- MOVIMIENTOS DEL INSUMO INS-001 ---");
        for (Movimiento movimiento : registro.filtrarPorInsumo("INS-001")) {
            System.out.println(movimiento);
        }

        System.out.println("\n--- MOVIMIENTOS DEL DEPOSITO ---");
        for (Movimiento movimiento : registro.filtrarPorSector("Deposito")) {
            System.out.println(movimiento);
        }

        // Comprobacion Singleton
        System.out.println("\n--- COMPROBACION SINGLETON ---");
        System.out.println("Instancia unica: "
                + (registro == RegistroInsumos.getInstancia()));
    }
}
