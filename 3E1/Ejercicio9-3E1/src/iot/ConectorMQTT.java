package iot;

import java.util.concurrent.atomic.AtomicReference;

public class ConectorMQTT implements ConectorIoT {
    private final AtomicReference<EstadoConexion> estado =
            new AtomicReference<>(EstadoConexion.DESCONECTADO);

    @Override
    public void inicializar(ConfiguracionIoT configuracion) throws ExcepcionInicializacion {
        if (!estado.compareAndSet(EstadoConexion.DESCONECTADO, EstadoConexion.CONECTANDO)) {
            throw new ExcepcionInicializacion("El conector MQTT no está disponible para inicializarse.");
        }

        try {
            configuracion.validar(getProtocolo());
            System.out.println("Inicializando conexión MQTT...");
            estado.set(EstadoConexion.CONECTADO);
            System.out.println("Conector MQTT conectado correctamente.");
        } catch (ExcepcionInicializacion e) {
            estado.set(EstadoConexion.ERROR);
            throw e;
        }
    }

    @Override
    public void desconectar() {
        estado.set(EstadoConexion.DESCONECTADO);
        System.out.println("Conector MQTT desconectado.");
    }

    @Override
    public void reconectar(ConfiguracionIoT configuracion) throws ExcepcionInicializacion {
        estado.set(EstadoConexion.DESCONECTADO);
        inicializar(configuracion);
    }

    @Override
    public EstadoConexion getEstado() {
        return estado.get();
    }

    @Override
    public String getProtocolo() {
        return "MQTT";
    }
}