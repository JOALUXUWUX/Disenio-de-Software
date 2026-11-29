package iot;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class RegistroFactorias {
    private final ConcurrentMap<String, CreadorConector> factorias =
            new ConcurrentHashMap<>();

    public void registrar(String protocolo, CreadorConector creador) {
        if (protocolo == null || protocolo.isBlank() || creador == null) {
            throw new IllegalArgumentException("El protocolo y la factoría son obligatorios.");
        }

        factorias.put(protocolo.toUpperCase(), creador);
        System.out.println("Factoría " + protocolo.toUpperCase() + " registrada.");
    }

    public CreadorConector obtener(String protocolo) {
        if (protocolo == null) {
            throw new IllegalArgumentException("Debe indicar un protocolo.");
        }

        CreadorConector creador = factorias.get(protocolo.toUpperCase());

        if (creador == null) {
            throw new IllegalArgumentException("No existe una factoría registrada para " + protocolo);
        }

        return creador;
    }

    public boolean eliminar(String protocolo) {
        if (protocolo == null) {
            return false;
        }

        return factorias.remove(protocolo.toUpperCase()) != null;
    }
}