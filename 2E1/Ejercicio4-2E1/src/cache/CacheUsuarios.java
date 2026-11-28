package cache;

import java.util.HashMap;
import java.util.Map;

public class CacheUsuarios {
    private final Map<String, String> usuarios;

    private CacheUsuarios() {
        usuarios = new HashMap<>();
        System.out.println("Cache de usuarios inicializada.");
    }

    private static class Instancia {
        private static final CacheUsuarios INSTANCE = new CacheUsuarios();
    }

    public static CacheUsuarios getInstance() {
        return Instancia.INSTANCE;
    }

    public synchronized void guardar(String clave, String usuario) {
        if (clave == null || clave.isBlank() || usuario == null || usuario.isBlank()) {
            System.out.println("Error: la clave y el usuario no pueden estar vacios.");
            return;
        }

        usuarios.put(clave, usuario);
        System.out.println("Usuario guardado: " + clave);
    }

    public synchronized String obtener(String clave) {
        if (!usuarios.containsKey(clave)) {
            System.out.println("No existe un usuario con la clave: " + clave);
            return null;
        }

        return usuarios.get(clave);
    }

    public synchronized void eliminar(String clave) {
        if (usuarios.containsKey(clave)) {
            usuarios.remove(clave);
            System.out.println("Usuario eliminado: " + clave);
        } else {
            System.out.println("No existe un usuario con la clave: " + clave);
        }
    }

    public synchronized boolean existe(String clave) {
        return usuarios.containsKey(clave);
    }

    public synchronized void actualizar(String clave, String nuevoUsuario) {
        if (usuarios.containsKey(clave)) {
            if (nuevoUsuario == null || nuevoUsuario.isBlank()) {
                System.out.println("Error: los datos del usuario no pueden estar vacios.");
                return;
            }

            usuarios.put(clave, nuevoUsuario);
            System.out.println("Usuario actualizado: " + clave);
        } else {
            System.out.println("No se puede actualizar. La clave no existe: " + clave);
        }
    }

    public synchronized int cantidadUsuarios() {
        return usuarios.size();
    }
}