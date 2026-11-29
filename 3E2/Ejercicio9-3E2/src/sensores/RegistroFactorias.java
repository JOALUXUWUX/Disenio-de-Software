package sensores;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class RegistroFactorias {
    private final ConcurrentMap<String, CreadorConector> factorias =
            new ConcurrentHashMap<>();

    public void registrar(String protocolo, CreadorConector creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) {
            throw new IllegalArgumentException("Protocolo y creador son obligatorios.");
        }

        factorias.put(protocolo.toUpperCase(), creador);
    }

    public CreadorConector obtener(String protocolo) {
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar un protocolo.");
        }

        CreadorConector creador = factorias.get(protocolo.toUpperCase());

        if (creador == null) {
            throw new IllegalArgumentException(
                    "No existe una factoría registrada para: " + protocolo
            );
        }

        return creador;
    }

    public boolean eliminar(String protocolo) {
        return factorias.remove(protocolo.toUpperCase()) != null;
    }

    public void mostrarProtocolos() {
        System.out.println("Protocolos registrados: " + factorias.keySet());
    }
}