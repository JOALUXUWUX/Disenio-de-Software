
package atencion;

public class TerminalAtencion {
    private final String nombre;
    private final GeneradorNumeros generador;

    public TerminalAtencion(String nombre) {
        this.nombre = nombre;
        this.generador = GeneradorNumeros.getInstancia();
    }

    public void solicitarNumero() {
        int numero = generador.generarNumero(nombre);
        System.out.println(nombre + " -> Numero " + numero);
    }

    public String getNombre() {
        return nombre;
    }
}
