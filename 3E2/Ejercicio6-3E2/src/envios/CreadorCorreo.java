package envios;

public class CreadorCorreo extends CreadorEnvio {

    @Override
    protected ServicioTransporte crearServicio() {
        return new CorreoPostal();
    }

    @Override
    protected void validarDestino(DatosEnvio datos) {
        String zona = datos.getZonaDestino();

        if (!zona.equals("urbana") && !zona.equals("rural") && !zona.equals("suburbana")) {
            throw new IllegalArgumentException("El correo postal no cubre esta zona.");
        }
    }
}