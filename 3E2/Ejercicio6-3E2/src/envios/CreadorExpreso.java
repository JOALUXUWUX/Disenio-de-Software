package envios;

public class CreadorExpreso extends CreadorEnvio {

    @Override
    protected ServicioTransporte crearServicio() {
        return new EnvioExpreso();
    }

    @Override
    protected void validarDestino(DatosEnvio datos) {
        String zona = datos.getZonaDestino();

        if (!zona.equals("urbana") && !zona.equals("suburbana")) {
            throw new IllegalArgumentException("El envío expreso solamente cubre zonas urbanas y suburbanas.");
        }
    }
}