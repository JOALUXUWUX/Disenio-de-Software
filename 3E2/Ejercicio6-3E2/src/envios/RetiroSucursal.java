package envios;

public class RetiroSucursal implements ServicioTransporte {

    @Override
    public ResultadoEnvio calcularEnvio(DatosEnvio datos) {
        return new ResultadoEnvio(0, "Disponible en 1 día");
    }
}