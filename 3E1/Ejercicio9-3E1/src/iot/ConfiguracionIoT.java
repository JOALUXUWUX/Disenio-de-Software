package iot;

import java.net.URI;

public class ConfiguracionIoT {
    private final String direccion;
    private final String usuario;
    private final String contrasena;
    private final boolean conexionSegura;

    public ConfiguracionIoT(String direccion, String usuario, String contrasena, boolean conexionSegura) {
        this.direccion = direccion;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.conexionSegura = conexionSegura;
    }

    public void validar(String protocolo) throws ExcepcionInicializacion {
        if (direccion == null || direccion.isBlank()) {
            throw new ExcepcionInicializacion("La dirección del servidor es obligatoria.");
        }
        if (usuario == null || usuario.isBlank() || contrasena == null || contrasena.isBlank()) {
            throw new ExcepcionInicializacion("Las credenciales de acceso son obligatorias.");
        }
        if (!conexionSegura) {
            throw new ExcepcionInicializacion("La conexión debe utilizar un canal seguro.");
        }

        try {
            URI uri = URI.create(direccion);
            String esquema = uri.getScheme();

            if (uri.getHost() == null || uri.getPort() == 0) {
                throw new ExcepcionInicializacion("La dirección del servidor no es válida.");
            }

            String esquemaEsperado = switch (protocolo.toUpperCase()) {
                case "MQTT" -> "mqtts";
                case "HTTP" -> "https";
                case "COAP" -> "coaps";
                default -> throw new ExcepcionInicializacion("Protocolo desconocido.");
            };

            if (!esquemaEsperado.equalsIgnoreCase(esquema)) {
                throw new ExcepcionInicializacion(
                        "El protocolo " + protocolo + " requiere utilizar " + esquemaEsperado + "."
                );
            }
        } catch (IllegalArgumentException e) {
            throw new ExcepcionInicializacion("La dirección ingresada tiene un formato incorrecto.", e);
        }
    }

    public String getDireccion() {
        return direccion;
    }

    public String getUsuario() {
        return usuario;
    }

    public boolean isConexionSegura() {
        return conexionSegura;
    }
}