package cumplimiento;

public class Main {

    public static void main(String[] args) {

        AuditoriaNotificaciones auditoria = new AuditoriaNotificaciones();
        GestorRiesgos gestor = new GestorRiesgos(auditoria);

        SistemaCumplimiento cumplimiento = new SistemaCumplimiento();

        // Se simula una incidencia para comprobar el aislamiento de errores.
        SistemaPrevencionLavado prevencion =
                new SistemaPrevencionLavado(true);

        SistemaReportesRegulatorios reportes =
                new SistemaReportesRegulatorios();

        Cliente cliente = new Cliente(
                "CLI-001",
                "Juan Perez",
                NivelRiesgo.MEDIO
        );

        gestor.registrarCliente(cliente);

        // Registro de los subsistemas regulatorios.
        gestor.registrarObservador(cumplimiento);
        gestor.registrarObservador(prevencion);
        gestor.registrarObservador(reportes);

        System.out.println("\n===== PRIMER CAMBIO DE PERFIL =====");

        // El cambio activa las notificaciones secuenciales.
        gestor.modificarPerfilRiesgo("CLI-001", NivelRiesgo.ALTO);

        System.out.println("\n===== SEGUNDO CAMBIO DE PERFIL =====");

        // Se elimina la incidencia simulada.
        gestor.eliminarObservador(prevencion);
        gestor.registrarObservador(new SistemaPrevencionLavado(false));

        gestor.modificarPerfilRiesgo("CLI-001", NivelRiesgo.CRITICO);

        // Consulta del estado actual del cliente.
        System.out.println("\n===== PERFIL ACTUAL DEL CLIENTE =====");
        System.out.println(gestor.obtenerCliente("CLI-001"));

        // Consulta de los resultados de auditoría.
        auditoria.mostrarAuditoria();
    }
}