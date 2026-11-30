package cumplimiento;

public class Main {
    public static void main(String[] args) {
        AuditoriaNotificaciones auditoria = new AuditoriaNotificaciones();
        GestorRiesgos gestor = new GestorRiesgos(auditoria);

        CuentaCorporativa cuenta = new CuentaCorporativa(
                "CTA-001",
                "Empresa Global S.A.",
                NivelRiesgo.MEDIO
        );

        SistemaPrevencionLavado prevencionLavado =
                new SistemaPrevencionLavado();

        // Se activa el fallo simulado cuando el riesgo llega a CRITICO.
        SistemaAnalisisLegal analisisLegal =
                new SistemaAnalisisLegal(true);

        SistemaReportesRegulatorios reportesRegulatorios =
                new SistemaReportesRegulatorios();

        gestor.agregarObservador(prevencionLavado);
        gestor.agregarObservador(analisisLegal);
        gestor.agregarObservador(reportesRegulatorios);

        System.out.println("========== SISTEMA DE CUMPLIMIENTO ==========");
        System.out.println("Cuenta registrada:");
        System.out.println(cuenta);

        // Primera modificación: todos los sistemas procesan correctamente.
        gestor.modificarNivelRiesgo(cuenta, NivelRiesgo.ALTO);

        // Segunda modificación: el análisis legal genera una incidencia.
        // Los demás observadores igualmente reciben el evento.
        gestor.modificarNivelRiesgo(cuenta, NivelRiesgo.CRITICO);

        // Se muestra el historial completo de auditoría.
        auditoria.mostrarAuditoria();

        // Se demuestra la eliminación de un observador.
        System.out.println("\nEliminando el sistema de análisis legal...");
        gestor.eliminarObservador(analisisLegal);

        gestor.modificarNivelRiesgo(cuenta, NivelRiesgo.BAJO);

        auditoria.mostrarAuditoria();
    }
}