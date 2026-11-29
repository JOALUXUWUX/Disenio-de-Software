package perfiles;

import java.util.List;

public class PerfilDocente implements PerfilUsuario {

    @Override
    public String getRol() {
        return "Docente";
    }

    @Override
    public List<String> getPermisos() {
        return List.of(
                "Gestionar materias",
                "Cargar calificaciones",
                "Publicar material de estudio"
        );
    }

    @Override
    public void mostrarPerfil() {
        System.out.println("\n=== PERFIL DE DOCENTE ===");
        System.out.println("Rol: " + getRol());
        System.out.println("Permisos:");

        for (String permiso : getPermisos()) {
            System.out.println("- " + permiso);
        }
    }
}