package titulos;

import java.util.Map;

public final class SolicitudTitulo {
    private final String idSolicitud;
    private final String titular;
    private final String identificacion;
    private final String propiedad;
    private final String ubicacion;
    private final String jurisdiccion;
    private final Map<String, String> datosLegales;

    public SolicitudTitulo(String idSolicitud, String titular,
                           String identificacion, String propiedad,
                           String ubicacion, String jurisdiccion,
                           Map<String, String> datosLegales) {
        this.idSolicitud = validarTexto(idSolicitud, "ID de solicitud");
        this.titular = validarTexto(titular, "Titular");
        this.identificacion = validarTexto(identificacion, "Identificación");
        this.propiedad = validarTexto(propiedad, "Propiedad");
        this.ubicacion = validarTexto(ubicacion, "Ubicación");
        this.jurisdiccion = validarTexto(jurisdiccion, "Jurisdicción").toUpperCase();

        if (datosLegales == null) {
            throw new IllegalArgumentException("Los datos legales son obligatorios.");
        }

        this.datosLegales = Map.copyOf(datosLegales);
    }

    private static String validarTexto(String valor, String campo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }
        return valor.trim();
    }

    public String getIdSolicitud() {
        return idSolicitud;
    }

    public String getTitular() {
        return titular;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getPropiedad() {
        return propiedad;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getJurisdiccion() {
        return jurisdiccion;
    }

    public Map<String, String> getDatosLegales() {
        return datosLegales;
    }
}