package iot;

public abstract class CreadorConector {
    public abstract ConectorIoT crearConector();

    public ConectorIoT crearEInicializar(
            ConfiguracionIoT configuracion,
            GestorMetricas metricas
    ) throws ExcepcionInicializacion {

        ConectorIoT conector = crearConector();

        try {
            conector.inicializar(configuracion);
            metricas.registrar(conector.getProtocolo(), conector.getEstado());
            return conector;
        } catch (ExcepcionInicializacion e) {
            metricas.registrar(conector.getProtocolo(), conector.getEstado());
            throw new ExcepcionInicializacion(
                    "Error al inicializar el conector " + conector.getProtocolo() + ": " + e.getMessage(), e
            );
        } catch (RuntimeException e) {
            metricas.registrar(conector.getProtocolo(), EstadoConexion.ERROR);
            throw new ExcepcionInicializacion("Error inesperado durante la inicialización.", e);
        }
    }
}