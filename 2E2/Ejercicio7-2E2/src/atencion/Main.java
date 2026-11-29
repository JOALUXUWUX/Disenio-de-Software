
package atencion;

public class Main {
    public static void main(String[] args) {
        TerminalAtencion terminal1 = new TerminalAtencion("Terminal 1");
        TerminalAtencion terminal2 = new TerminalAtencion("Terminal 2");
        TerminalAtencion terminal3 = new TerminalAtencion("Terminal 3");

        System.out.println("\n--- SOLICITUDES DE ATENCION ---");

        for (int i = 0; i < 7; i++) {
            terminal1.solicitarNumero();
            terminal2.solicitarNumero();
            terminal3.solicitarNumero();
        }

        GeneradorNumeros generador = GeneradorNumeros.getInstancia();

        System.out.println("\nUltimo numero emitido: "
                + generador.getUltimoNumero());

        generador.mostrarHistorial();

        System.out.println("\n--- COMPROBACION SINGLETON ---");
        System.out.println("Las tres terminales utilizan el mismo generador.");
        System.out.println("Instancia unica: "
                + (generador == GeneradorNumeros.getInstancia()));
    }
}
