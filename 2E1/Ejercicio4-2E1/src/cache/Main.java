package cache;

public class Main {
    public static void main(String[] args) {
        CacheUsuarios cache1 = CacheUsuarios.getInstance();
        CacheUsuarios cache2 = CacheUsuarios.getInstance();

        System.out.println("=== SERVICIO DE CACHE DE USUARIOS ===");
        System.out.println("¿Es la misma instancia? " + (cache1 == cache2));

        System.out.println("\n--- ALMACENAR USUARIOS ---");
        cache1.guardar("U001", "Juan Perez");
        cache1.guardar("U002", "Maria Lopez");
        cache2.guardar("U003", "Carlos Gomez");

        System.out.println("\n--- RECUPERAR USUARIOS ---");
        System.out.println("U001: " + cache1.obtener("U001"));
        System.out.println("U002: " + cache2.obtener("U002"));

        System.out.println("\n--- VALIDAR EXISTENCIA ---");
        System.out.println("¿Existe U001? " + cache1.existe("U001"));
        System.out.println("¿Existe U004? " + cache1.existe("U004"));

        System.out.println("\n--- ACTUALIZAR USUARIO ---");
        cache2.actualizar("U002", "Maria Gonzalez");
        System.out.println("Nuevo dato U002: " + cache1.obtener("U002"));

        System.out.println("\n--- ELIMINAR USUARIO ---");
        cache1.eliminar("U003");
        System.out.println("¿Existe U003? " + cache2.existe("U003"));

        System.out.println("\n--- ESTADO FINAL ---");
        System.out.println("Usuarios almacenados: " + cache1.cantidadUsuarios());

        System.out.println("\n=== FIN DE LA EJECUCION ===");
    }
}