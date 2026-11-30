package cumplimiento;

public class SistemaPrevencionLavado implements ObservadorRiesgo {

    @Override
    public String obtenerNombre() {
        return "Sistema de Prevención de Lavado";
    }

    @Override
    public void actualizar(EventoRiesgo evento) {
        System.out.println("[PREVENCIÓN DE LAVADO] Analizando cuenta "
                + evento.identificadorCuenta());

        if (evento.nivelNuevo() == NivelRiesgo.ALTO ||
                evento.nivelNuevo() == NivelRiesgo.CRITICO) {
            System.out.println("Se requiere una revisión adicional de la cuenta.");
        } else {
            System.out.println("No se detectan condiciones de riesgo elevado.");
        }
    }
}