package sensores;

import java.io.IOException;

public abstract class CreadorConector {

    protected abstract ConectorProtocolo crearConector();

    public ConectorProtocolo crearConectorConfigurado(ConfiguracionSensor configuracion)
            throws IOException {
        ConectorProtocolo conector = crearConector();

        try {
            conector.inicializar(configuracion);
            return conector;
        } catch (IOException | RuntimeException e) {
            conector.cerrar();
            throw new IOException(
                    "No se pudo inicializar el protocolo " + configuracion.getProtocolo()
                            + ": " + e.getMessage(), e
            );
        }
    }
}