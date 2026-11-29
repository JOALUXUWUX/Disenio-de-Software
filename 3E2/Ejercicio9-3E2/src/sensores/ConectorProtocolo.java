package sensores;

import java.io.IOException;

public interface ConectorProtocolo {
    void inicializar(ConfiguracionSensor configuracion) throws IOException;
    double leerDato() throws IOException;
    void cerrar();
    EstadoConexion getEstado();
}