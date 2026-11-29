
package atencion;

import java.time.LocalDateTime;

public class RegistroAtencion {
    private final int numero;
    private final String terminal;
    private final LocalDateTime fechaHora;

    public RegistroAtencion(int numero, String terminal) {
        this.numero = numero;
        this.terminal = terminal;
        this.fechaHora = LocalDateTime.now();
    }

    public int getNumero() {
        return numero;
    }

    public String getTerminal() {
        return terminal;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    @Override
    public String toString() {
        return numero + " - " + terminal + " - " + fechaHora;
    }
}
