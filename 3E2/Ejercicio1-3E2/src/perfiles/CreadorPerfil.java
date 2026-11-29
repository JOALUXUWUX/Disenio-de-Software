package perfiles;

public abstract class CreadorPerfil {

    public abstract PerfilUsuario crearPerfil();

    public void registrarUsuario() {
        PerfilUsuario perfil = crearPerfil();

        System.out.println("\nPerfil creado correctamente.");
        perfil.mostrarPerfil();
    }
}