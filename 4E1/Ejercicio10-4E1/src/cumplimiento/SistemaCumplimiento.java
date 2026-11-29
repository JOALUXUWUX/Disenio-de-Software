package cumplimiento;

public class SistemaCumplimiento implements ObservadorRiesgo {

    @Override
    public void procesarEvento(EventoRiesgo evento) {
        System.out.println("\n[Cumplimiento Legal]");
        System.out.println("Verificando políticas legales del cliente: "
                + evento.nombreCliente());
        System.out.println("Nivel de riesgo actualizado: " + evento.riesgoNuevo());
        System.out.println("Verificación legal completada.");
    }
}