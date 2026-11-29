package cumplimiento;

public class SistemaPrevencionLavado implements ObservadorRiesgo {

    private final boolean simularIncidencia;

    public SistemaPrevencionLavado(boolean simularIncidencia) {
        this.simularIncidencia = simularIncidencia;
    }

    @Override
    public void procesarEvento(EventoRiesgo evento) throws Exception {
        System.out.println("\n[Prevención de Lavado de Dinero]");
        System.out.println("Analizando perfil del cliente: " + evento.nombreCliente());
        System.out.println("Evaluando nuevo nivel: " + evento.riesgoNuevo());

        if (simularIncidencia) {
            throw new Exception("No fue posible completar el análisis de prevención.");
        }

        System.out.println("Análisis de prevención completado.");
    }
}