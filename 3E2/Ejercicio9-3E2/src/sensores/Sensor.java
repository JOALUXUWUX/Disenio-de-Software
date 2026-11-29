package sensores;

import java.io.IOException;

public interface Sensor {
    double leerDato() throws IOException;
    String getIdentificador();
}