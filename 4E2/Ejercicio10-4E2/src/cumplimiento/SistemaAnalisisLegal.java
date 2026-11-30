package cumplimiento;

public class SistemaAnalisisLegal implements ObservadorRiesgo {
    private final boolean simularFallo;

    public SistemaAnalisisLegal(boolean simularFallo) {
        this.simularFallo = simularFallo;
    }

    @Override
    public String obtenerNombre() {
        return "Sistema de Análisis Legal";
    }

    @Override
    public void actualizar(EventoRiesgo evento) throws Exception {
        System.out.println("[ANÁLISIS LEGAL] Revisando modificación de riesgo...");

        if (simularFallo && evento.nivelNuevo() == NivelRiesgo.CRITICO) {
            throw new Exception("Error simulado al consultar el expediente legal.");
        }

        System.out.println("Revisión legal completada para la cuenta "
                + evento.identificadorCuenta());
    }
}