
package biblioteca;

public class ConfiguracionBiblioteca {
    private static final ConfiguracionBiblioteca INSTANCIA = new ConfiguracionBiblioteca();

    private String nombreBiblioteca;
    private int maxLibrosPorSocio;
    private int plazoDevolucion;

    private ConfiguracionBiblioteca() {
        nombreBiblioteca = "Biblioteca Central";
        maxLibrosPorSocio = 5;
        plazoDevolucion = 15;
    }

    public static ConfiguracionBiblioteca getInstancia() {
        return INSTANCIA;
    }

    public String getNombreBiblioteca() {
        return nombreBiblioteca;
    }

    public void setNombreBiblioteca(String nombreBiblioteca) {
        if (nombreBiblioteca == null || nombreBiblioteca.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        }
        this.nombreBiblioteca = nombreBiblioteca;
    }

    public int getMaxLibrosPorSocio() {
        return maxLibrosPorSocio;
    }

    public void setMaxLibrosPorSocio(int maxLibrosPorSocio) {
        if (maxLibrosPorSocio <= 0) {
            throw new IllegalArgumentException("El maximo de libros debe ser mayor a cero.");
        }
        this.maxLibrosPorSocio = maxLibrosPorSocio;
    }

    public int getPlazoDevolucion() {
        return plazoDevolucion;
    }

    public void setPlazoDevolucion(int plazoDevolucion) {
        if (plazoDevolucion <= 0) {
            throw new IllegalArgumentException("El plazo debe ser mayor a cero.");
        }
        this.plazoDevolucion = plazoDevolucion;
    }

    public void mostrarConfiguracion() {
        System.out.println("Biblioteca: " + nombreBiblioteca);
        System.out.println("Maximo de libros por socio: " + maxLibrosPorSocio);
        System.out.println("Plazo de devolucion: " + plazoDevolucion + " dias");
    }
}
