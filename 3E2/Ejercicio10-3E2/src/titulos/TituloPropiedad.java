package titulos;

public interface TituloPropiedad {
    String getCodigoNotarial();
    String getJurisdiccion();
    String getContenido();
    String getHash();
    String getFirma();
    boolean verificarIntegridad(ServicioFirmaDigital servicio);
    void mostrarDocumento();
}