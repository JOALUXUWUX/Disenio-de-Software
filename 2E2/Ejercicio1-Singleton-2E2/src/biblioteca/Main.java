
package biblioteca;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTION DE BIBLIOTECA ===");

        ModuloPrestamos prestamos = new ModuloPrestamos();
        ModuloConsultas consultas = new ModuloConsultas();

        prestamos.mostrarConfiguracion();
        consultas.mostrarConfiguracion();

        System.out.println("\n--- COMPROBACION SINGLETON ---");

        boolean mismaInstancia =
                ConfiguracionBiblioteca.getInstancia() ==
                        ConfiguracionBiblioteca.getInstancia();

        System.out.println("¿Ambos modulos utilizan la misma instancia? " + mismaInstancia);

        System.out.println("\n--- MODIFICACION DE CONFIGURACION ---");

        prestamos.modificarMaximoLibros(8);
        consultas.modificarPlazoDevolucion(20);

        System.out.println("\n--- CONFIGURACION ACTUALIZADA ---");

        prestamos.mostrarConfiguracion();
        consultas.mostrarConfiguracion();

        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
