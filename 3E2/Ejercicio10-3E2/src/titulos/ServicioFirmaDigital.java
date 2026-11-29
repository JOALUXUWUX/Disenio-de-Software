package titulos;

import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Base64;

public class ServicioFirmaDigital {
    private final PrivateKey clavePrivada;
    private final PublicKey clavePublica;

    public ServicioFirmaDigital() {
        try {
            KeyPairGenerator generador = KeyPairGenerator.getInstance("RSA");
            generador.initialize(2048);

            KeyPair par = generador.generateKeyPair();
            this.clavePrivada = par.getPrivate();
            this.clavePublica = par.getPublic();

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(
                    "No se pudieron generar las claves criptográficas.", e
            );
        }
    }

    public String firmar(String contenido) {
        try {
            Signature firma = Signature.getInstance("SHA256withRSA");
            firma.initSign(clavePrivada);
            firma.update(contenido.getBytes(StandardCharsets.UTF_8));

            return Base64.getEncoder().encodeToString(firma.sign());

        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo firmar el documento.", e);
        }
    }

    public boolean verificar(String contenido, String firmaCodificada) {
        try {
            Signature verificador = Signature.getInstance("SHA256withRSA");
            verificador.initVerify(clavePublica);
            verificador.update(contenido.getBytes(StandardCharsets.UTF_8));

            byte[] firma = Base64.getDecoder().decode(firmaCodificada);

            return verificador.verify(firma);

        } catch (GeneralSecurityException | IllegalArgumentException e) {
            return false;
        }
    }
}