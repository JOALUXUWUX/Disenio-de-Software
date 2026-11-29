package envios;

public abstract class CreadorEnvio {

    protected abstract ServicioTransporte crearServicio();

    protected abstract void validarDestino(DatosEnvio datos);

    public ResultadoEnvio procesarEnvio(DatosEnvio datos) {
        if (datos == null) {
            throw new IllegalArgumentException("Los datos del envío son obligatorios.");
        }

        validarDestino(datos);

        ServicioTransporte servicio = crearServicio();

        return servicio.calcularEnvio(datos);
    }
}