package iot;

public interface ConectorIoT {
    void inicializar(ConfiguracionIoT configuracion) throws ExcepcionInicializacion;
    void desconectar();
    void reconectar(ConfiguracionIoT configuracion) throws ExcepcionInicializacion;
    EstadoConexion getEstado();
    String getProtocolo();
}