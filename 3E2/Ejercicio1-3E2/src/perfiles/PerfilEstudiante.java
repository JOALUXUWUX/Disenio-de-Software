package perfiles;

import java.util.List;

public class PerfilEstudiante implements PerfilUsuario {

    @Override
    public String getRol() {
        return "Estudiante";
    }

    @Override
    public List<String> getPermisos() {
        return List.of(
                "Consultar materias",
                "Visualizar calificaciones",
                "Acceder al material de estudio"
        );
    }

    @Override
    public void mostrarPerfil() {
        System.out.println("\n=== PERFIL DE ESTUDIANTE ===");
        System.out.println("Rol: " + getRol());
        System.out.println("Permisos:");

        for (String permiso : getPermisos()) {
            System.out.println("- " + permiso);
        }
    }
}