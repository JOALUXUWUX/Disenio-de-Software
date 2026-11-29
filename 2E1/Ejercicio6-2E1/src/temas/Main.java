package temas;

public class Main {
    public static void main(String[] args) {
        GestorTemas vistaPrincipal = GestorTemas.getInstance();
        GestorTemas vistaConfiguracion = GestorTemas.getInstance();

        System.out.println("=== GESTOR DE TEMAS Y APARIENCIA ===");
        System.out.println("¿Ambas vistas utilizan la misma instancia? " + (vistaPrincipal == vistaConfiguracion));

        System.out.println("\n--- CONFIGURACION INICIAL ---");
        System.out.println("Vista principal:");
        vistaPrincipal.mostrarConfiguracion();

        System.out.println("\n--- CAMBIAR TEMA DESDE CONFIGURACION ---");
        vistaConfiguracion.cambiarTema();

        System.out.println("\n--- CONSULTAR DESDE VISTA PRINCIPAL ---");
        vistaPrincipal.mostrarConfiguracion();

        System.out.println("\n--- ESTABLECER TEMA CLARO ---");
        vistaPrincipal.establecerTema("Claro");

        System.out.println("\n--- CONSULTAR DESDE CONFIGURACION ---");
        vistaConfiguracion.mostrarConfiguracion();

        System.out.println("\n--- VALIDAR TEMA NO PERMITIDO ---");
        vistaPrincipal.establecerTema("Azul");

        System.out.println("\n=== FIN DE LA EJECUCION ===");
    }
}