package sensores;

import java.io.IOException;

public class SensorAmbiental implements Sensor {
    private final ConfiguracionSensor configuracion;
    private final ConectorProtocolo conector;

    public SensorAmbiental(ConfiguracionSensor configuracion, ConectorProtocolo conector) {
        this.configuracion = configuracion;
        this.conector = conector;
    }

    @Override
    public double leerDato() throws IOException {
        return conector.leerDato();
    }

    @Override
    public String getIdentificador() {
        return configuracion.getIdentificador();
    }
}