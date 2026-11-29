package titulos;

import java.util.Set;

public final class ContextoJurisdiccion {
    private final String codigo;
    private final String nombre;
    private final String entidadEmisora;
    private final Set<String> requisitosObligatorios;

    public ContextoJurisdiccion(String codigo, String nombre,
                                String entidadEmisora,
                                Set<String> requisitosObligatorios) {
        if (codigo == null || codigo.isBlank()
                || nombre == null || nombre.isBlank()
                || entidadEmisora == null || entidadEmisora.isBlank()) {
            throw new IllegalArgumentException("Contexto de jurisdicción incompleto.");
        }

        if (requisitosObligatorios == null || requisitosObligatorios.isEmpty()) {
            throw new IllegalArgumentException("Debe definir requisitos legales.");
        }

        this.codigo = codigo.toUpperCase();
        this.nombre = nombre;
        this.entidadEmisora = entidadEmisora;
        this.requisitosObligatorios = Set.copyOf(requisitosObligatorios);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEntidadEmisora() {
        return entidadEmisora;
    }

    public Set<String> getRequisitosObligatorios() {
        return requisitosObligatorios;
    }
}