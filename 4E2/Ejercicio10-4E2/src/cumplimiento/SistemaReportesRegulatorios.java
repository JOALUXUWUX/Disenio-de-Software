package cumplimiento;

public class SistemaReportesRegulatorios implements ObservadorRiesgo {

    @Override
    public String obtenerNombre() {
        return "Sistema de Reportes Regulatorios";
    }

    @Override
    public void actualizar(EventoRiesgo evento) {
        System.out.println("[REPORTES REGULATORIOS] Preparando notificación...");

        if (evento.nivelNuevo() == NivelRiesgo.ALTO ||
                evento.nivelNuevo() == NivelRiesgo.CRITICO) {
            System.out.println("Se generó un reporte prioritario para la cuenta "
                    + evento.identificadorCuenta());
        } else {
            System.out.println("Se registró el cambio de riesgo de la cuenta "
                    + evento.identificadorCuenta());
        }
    }
}