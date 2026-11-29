package titulos;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public final class TituloPropiedadArgentina implements TituloPropiedad {
    private final String codigoNotarial;
    private final String contenido;
    private final String hash;
    private final String firma;
    private final String contenidoFirmado;

    TituloPropiedadArgentina(String codigoNotarial, String contenido,
                             String hash, String firma,
                             String contenidoFirmado) {
        this.codigoNotarial = codigoNotarial;
        this.contenido = contenido;
        this.hash = hash;
        this.firma = firma;
        this.contenidoFirmado = contenidoFirmado;
    }

    @Override
    public String getCodigoNotarial() {
        return codigoNotarial;
    }

    @Override
    public String getJurisdiccion() {
        return "ARGENTINA";
    }

    @Override
    public String getContenido() {
        return contenido;
    }

    @Override
    public String getHash() {
        return hash;
    }

    @Override
    public String getFirma() {
        return firma;
    }

    @Override
    public boolean verificarIntegridad(ServicioFirmaDigital servicio) {
        try {
            byte[] datos = contenido.getBytes(StandardCharsets.UTF_8);
            String hashActual = HexFormat.of().formatHex(
                    MessageDigest.getInstance("SHA-256").digest(datos)
            );

            return hash.equals(hashActual)
                    && servicio.verificar(contenidoFirmado, firma);

        } catch (NoSuchAlgorithmException e) {
            return false;
        }
    }

    @Override
    public void mostrarDocumento() {
        System.out.println("\n===== TÍTULO DE PROPIEDAD =====");
        System.out.println("Jurisdicción: ARGENTINA");
        System.out.println(contenido);
        System.out.println("Código notarial: " + codigoNotarial);
        System.out.println("Hash SHA-256: " + hash);
        System.out.println("Firma criptográfica: " + firma);
        System.out.println("================================");
    }
}