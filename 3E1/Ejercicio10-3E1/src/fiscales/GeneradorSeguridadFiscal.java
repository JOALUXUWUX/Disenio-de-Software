package fiscales;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.UUID;

public final class GeneradorSeguridadFiscal {
    private GeneradorSeguridadFiscal() {}

    public record DatosSeguridad(String codigoAutorizacion, String selloDigital) {}

    public static DatosSeguridad generar(ContextoFiscal contexto) throws ExcepcionFiscal {
        String autorizacion = UUID.randomUUID().toString();
        String contenido = contexto.getPais() + "|" +
                contexto.getIdentificacionEmisor() + "|" +
                contexto.getIdentificacionReceptor() + "|" +
                contexto.getImporte().toPlainString() + "|" +
                contexto.getMoneda() + "|" + autorizacion;

        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] resultado = digest.digest(contenido.getBytes(StandardCharsets.UTF_8));
            String sello = HexFormat.of().formatHex(resultado);
            return new DatosSeguridad(autorizacion, sello);
        } catch (NoSuchAlgorithmException e) {
            throw new ExcepcionFiscal("No se pudo generar el sello digital.", e);
        }
    }
}