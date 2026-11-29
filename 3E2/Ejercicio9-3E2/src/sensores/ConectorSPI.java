package sensores;

import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;

public class ConectorSPI implements ConectorProtocolo {
    private volatile EstadoConexion estado = EstadoConexion.DESCONECTADO;

    @Override
    public synchronized void inicializar(ConfiguracionSensor configuracion) throws IOException {
        estado = EstadoConexion.INICIALIZANDO;

        try {
            int chipSelect = configuracion.getDireccion();
            int frecuencia = configuracion.obtenerParametro("frecuencia", 1000000);
            int modo = configuracion.obtenerParametro("modo", 0);

            if (chipSelect < 0 || chipSelect > 3) {
                throw new IOException("Chip Select SPI debe estar entre 0 y 3.");
            }
            if (frecuencia < 1000 || frecuencia > 50000000) {
                throw new IOException("Frecuencia SPI fuera del rango permitido.");
            }
            if (modo < 0 || modo > 3) {
                throw new IOException("El modo SPI debe estar entre 0 y 3.");
            }
            if (configuracion.simularFallo()) {
                throw new IOException("Fallo simulado al inicializar SPI.");
            }

            estado = EstadoConexion.CONECTADO;
            System.out.println("Conector SPI inicializado correctamente.");
        } catch (IOException e) {
            estado = EstadoConexion.ERROR;
            throw e;
        }
    }

    @Override
    public synchronized double leerDato() throws IOException {
        if (estado != EstadoConexion.CONECTADO) {
            throw new IOException("El conector SPI no está conectado.");
        }

        return ThreadLocalRandom.current().nextDouble(15.0, 35.0);
    }

    @Override
    public synchronized void cerrar() {
        estado = EstadoConexion.DESCONECTADO;
    }

    @Override
    public EstadoConexion getEstado() {
        return estado;
    }
}