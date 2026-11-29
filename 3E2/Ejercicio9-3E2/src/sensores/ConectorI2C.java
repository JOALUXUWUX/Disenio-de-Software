package sensores;

import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;

public class ConectorI2C implements ConectorProtocolo {
    private volatile EstadoConexion estado = EstadoConexion.DESCONECTADO;

    @Override
    public synchronized void inicializar(ConfiguracionSensor configuracion) throws IOException {
        estado = EstadoConexion.INICIALIZANDO;

        try {
            int direccion = configuracion.getDireccion();
            int frecuencia = configuracion.obtenerParametro("frecuencia", 100000);

            if (direccion < 3 || direccion > 119) {
                throw new IOException("La dirección I2C debe estar entre 3 y 119.");
            }
            if (frecuencia != 100000 && frecuencia != 400000 && frecuencia != 1000000) {
                throw new IOException("Frecuencia I2C no permitida.");
            }
            if (configuracion.simularFallo()) {
                throw new IOException("Fallo simulado al inicializar I2C.");
            }

            estado = EstadoConexion.CONECTADO;
            System.out.println("Conector I2C inicializado correctamente.");
        } catch (IOException e) {
            estado = EstadoConexion.ERROR;
            throw e;
        }
    }

    @Override
    public synchronized double leerDato() throws IOException {
        if (estado != EstadoConexion.CONECTADO) {
            throw new IOException("El conector I2C no está conectado.");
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