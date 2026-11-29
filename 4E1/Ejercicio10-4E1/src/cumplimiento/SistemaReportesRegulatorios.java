package cumplimiento;

public class SistemaReportesRegulatorios implements ObservadorRiesgo {

    @Override
    public void procesarEvento(EventoRiesgo evento) {
        System.out.println("\n[Reportes Regulatorios]");
        System.out.println("Generando reporte para el cliente: " + evento.nombreCliente());
        System.out.println("Riesgo anterior: " + evento.riesgoAnterior());
        System.out.println("Riesgo actual: " + evento.riesgoNuevo());
        System.out.println("Reporte regulatorio generado correctamente.");
    }
}