package noticias;

import java.util.HashSet;
import java.util.Set;

public class Usuario implements ObservadorNoticia {
    private final String nombre;
    private final Set<CategoriaNoticia> categoriasSuscritas;

    public Usuario(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        this.nombre = nombre;
        this.categoriasSuscritas = new HashSet<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void suscribirse(SistemaPublicaciones sistema, CategoriaNoticia categoria) {
        sistema.suscribir(categoria, this);
        categoriasSuscritas.add(categoria);
    }

    public void cancelarSuscripcion(SistemaPublicaciones sistema, CategoriaNoticia categoria) {
        sistema.cancelarSuscripcion(categoria, this);
        categoriasSuscritas.remove(categoria);
    }

    @Override
    public void recibirNoticia(Noticia noticia) {
        System.out.println("\n[AVISO PARA " + nombre.toUpperCase() + "]");
        System.out.println(noticia);
    }

    public void mostrarSuscripciones() {
        System.out.println("\nSuscripciones de " + nombre + ":");

        if (categoriasSuscritas.isEmpty()) {
            System.out.println("No tiene categorías suscritas.");
        } else {
            for (CategoriaNoticia categoria : categoriasSuscritas) {
                System.out.println("- " + categoria);
            }
        }
    }
}