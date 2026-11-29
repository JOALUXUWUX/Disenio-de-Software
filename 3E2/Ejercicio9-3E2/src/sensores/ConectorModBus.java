package sensores;

import java.io.IOException;
import java.util.concurrent.ThreadLocalRandom;

public class ConectorModBus implements ConectorProtocolo {
    private volatile EstadoConexion estado = EstadoConexion.DESCONECTADO;

    @Override
    public synchronized void inicializar(ConfiguracionSensor configuracion) throws IOException {
        estado = EstadoConexion.INICIALIZANDO;

        try {
            int direccion = configuracion.getDireccion();
            int velocidad = configuracion.obtenerParametro("baudRate", 9600);

            if (direccion < 1 || direccion > 247) {
                throw new IOException("La dirección ModBus debe estar entre 1 y 247.");
            }
            if (velocidad < 9600 || velocidad > 115200) {
                throw new IOException("Velocidad ModBus fuera del rango permitido.");
            }
            if (configuracion.simularFallo()) {
                throw new IOException("Fallo simulado al inicializar ModBus.");
            }

            estado = EstadoConexion.CONECTADO;
            System.out.println("Conector ModBus inicializado correctamente.");
        } catch (IOException e) {
            estado = EstadoConexion.ERROR;
            throw e;
        }
    }

    @Override
    public synchronized double leerDato() throws IOException {
        if (estado != EstadoConexion.CONECTADO) {
            throw new IOException("El conector ModBus no está conectado.");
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