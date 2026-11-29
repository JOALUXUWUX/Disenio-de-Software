package envios;

public class CorreoPostal implements ServicioTransporte {

    @Override
    public ResultadoEnvio calcularEnvio(DatosEnvio datos) {
        double costo = 1000 + (datos.getPeso() * 500) + (datos.getDistancia() * 10);

        return new ResultadoEnvio(costo, "Entre 3 y 7 días");
    }
}