package envios;

public class EnvioExpreso implements ServicioTransporte {

    @Override
    public ResultadoEnvio calcularEnvio(DatosEnvio datos) {
        double costoBase = 2500;
        double costoPeso = datos.getPeso() * 800;
        double costoDistancia = datos.getDistancia() * 20;
        double recargo = 1500;

        double costoTotal = costoBase + costoPeso + costoDistancia + recargo;

        return new ResultadoEnvio(costoTotal, "Entre 1 y 2 días");
    }
}