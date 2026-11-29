package fiscales;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public final class RegistroCreadores {
    private final ConcurrentMap<String, CreadorComprobante> creadores =
            new ConcurrentHashMap<>();

    public void registrar(String pais, CreadorComprobante creador) {
        if (pais == null || pais.isBlank())
            throw new IllegalArgumentException("El país no puede estar vacío.");

        if (creador == null)
            throw new IllegalArgumentException("El creador no puede ser nulo.");

        creadores.put(pais.strip().toUpperCase(), creador);
    }

    public CreadorComprobante obtener(String pais) throws ExcepcionFiscal {
        if (pais == null || pais.isBlank())
            throw new ExcepcionFiscal("Debe especificar un país.");

        CreadorComprobante creador = creadores.get(pais.strip().toUpperCase());

        if (creador == null)
            throw new ExcepcionFiscal("No existe una factoría registrada para: " + pais);

        return creador;
    }

    public void eliminar(String pais) {
        if (pais != null && !pais.isBlank())
            creadores.remove(pais.strip().toUpperCase());
    }
}