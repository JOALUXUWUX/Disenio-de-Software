package titulos;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Map;
import java.util.TreeMap;

public abstract class CreadorTitulo {
    private final ContextoJurisdiccion contexto;

    protected CreadorTitulo(ContextoJurisdiccion contexto) {
        if (contexto == null) {
            throw new IllegalArgumentException("El contexto es obligatorio.");
        }
        this.contexto = contexto;
    }

    protected abstract TituloPropiedad construirTitulo(
            String codigo, String contenido, String hash,
            String firma, String contenidoFirmado
    );

    public final TituloPropiedad emitir(
            SolicitudTitulo solicitud,
            ValidadorIdentidad validadorIdentidad,
            ValidadorLegal validadorLegal,
            CodigoNotarial generadorCodigo,
            ServicioFirmaDigital servicioFirma
    ) {
        if (solicitud == null || validadorIdentidad == null
                || validadorLegal == null || generadorCodigo == null
                || servicioFirma == null) {
            throw new IllegalArgumentException(
                    "Faltan componentes obligatorios para emitir el título."
            );
        }

        validadorIdentidad.validar(solicitud);
        validadorLegal.validar(solicitud, contexto);

        String codigo = generadorCodigo.generar(contexto.getCodigo());
        String contenido = construirContenido(solicitud, contexto);
        String hash = calcularHash(contenido);
        String contenidoFirmado = contenido + "\n"
                + "CODIGO_NOTARIAL=" + codigo + "\n"
                + "HASH=" + hash;

        String firma = servicioFirma.firmar(contenidoFirmado);

        return construirTitulo(
                codigo, contenido, hash, firma, contenidoFirmado
        );
    }

    private String construirContenido(
            SolicitudTitulo solicitud,
            ContextoJurisdiccion contexto
    ) {
        StringBuilder contenido = new StringBuilder();

        contenido.append("DOCUMENTO ELECTRONICO DE PROPIEDAD\n");
        contenido.append("Jurisdiccion: ").append(contexto.getNombre()).append("\n");
        contenido.append("Entidad emisora: ")
                .append(contexto.getEntidadEmisora()).append("\n");
        contenido.append("Solicitud: ").append(solicitud.getIdSolicitud()).append("\n");
        contenido.append("Titular: ").append(solicitud.getTitular()).append("\n");
        contenido.append("Identificacion: ")
                .append(solicitud.getIdentificacion()).append("\n");
        contenido.append("Propiedad: ").append(solicitud.getPropiedad()).append("\n");
        contenido.append("Ubicacion: ").append(solicitud.getUbicacion()).append("\n");
        contenido.append("Datos legales:\n");

        Map<String, String> datosOrdenados =
                new TreeMap<>(solicitud.getDatosLegales());

        datosOrdenados.forEach((clave, valor) ->
                contenido.append("- ").append(clave)
                        .append(": ").append(valor).append("\n")
        );

        return contenido.toString();
    }

    private String calcularHash(String contenido) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] resultado = digest.digest(
                    contenido.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(resultado);

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("No se pudo calcular el hash.", e);
        }
    }

    public final ContextoJurisdiccion getContexto() {
        return contexto;
    }
}