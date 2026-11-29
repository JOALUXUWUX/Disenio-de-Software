
package catalogo;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CATALOGO DE BIBLIOTECA ===");

        PantallaPersonal personal = new PantallaPersonal();
        PantallaConsulta consulta = new PantallaConsulta();

        System.out.println("\n--- INCORPORANDO LIBROS ---");

        personal.incorporarLibro("L001", "El Principito", "Antoine de Saint-Exupery", 5);
        personal.incorporarLibro("L002", "Don Quijote", "Miguel de Cervantes", 3);
        personal.incorporarLibro("L003", "Cien años de soledad", "Gabriel Garcia Marquez", 4);

        System.out.println("\n--- COMPROBANDO CODIGO DUPLICADO ---");

        personal.incorporarLibro("L001", "Otro libro", "Autor de prueba", 2);

        System.out.println("\n--- CONSULTANDO DESDE OTRA PANTALLA ---");

        consulta.mostrarCatalogo();

        System.out.println("\n--- BUSCANDO POR TITULO ---");
        consulta.buscarPorTitulo("Principito");

        System.out.println("\n--- BUSCANDO POR AUTOR ---");
        consulta.buscarPorAutor("Cervantes");

        System.out.println("\n--- ACTUALIZANDO EJEMPLARES ---");

        personal.actualizarEjemplares("L001", 10);

        System.out.println("\n--- CONSULTANDO CATALOGO ACTUALIZADO ---");

        consulta.mostrarCatalogo();

        System.out.println("\n--- COMPROBACION SINGLETON ---");

        boolean mismaInstancia =
                CatalogoLibros.getInstancia() ==
                        CatalogoLibros.getInstancia();

        System.out.println("¿Ambas pantallas utilizan el mismo catalogo? " + mismaInstancia);

        System.out.println("\n=== FIN DEL SISTEMA ===");
    }
}
