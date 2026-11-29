package titulos;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class RegistroCreadores {
    private final ConcurrentMap<String, CreadorTitulo> creadores =
            new ConcurrentHashMap<>();

    public void registrar(String jurisdiccion, CreadorTitulo creador) {
        if (jurisdiccion == null || jurisdiccion.isBlank() || creador == null) {
            throw new IllegalArgumentException(
                    "La jurisdicción y el creador son obligatorios."
            );
        }

        String clave = jurisdiccion.toUpperCase();

        if (!clave.equals(creador.getContexto().getCodigo())) {
            throw new IllegalArgumentException(
                    "La jurisdicción no coincide con el creador."
            );
        }

        creadores.put(clave, creador);
    }

    public CreadorTitulo obtener(String jurisdiccion) {
        if (jurisdiccion == null || jurisdiccion.isBlank()) {
            throw new IllegalArgumentException("Debe indicar una jurisdicción.");
        }

        CreadorTitulo creador = creadores.get(jurisdiccion.toUpperCase());

        if (creador == null) {
            throw new IllegalArgumentException(
                    "No existe un creador para la jurisdicción indicada."
            );
        }

        return creador;
    }

    public void mostrarJurisdicciones() {
        System.out.println("Jurisdicciones disponibles: " + creadores.keySet());
    }
}