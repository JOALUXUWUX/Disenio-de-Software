package documentos;

public class Main {
    public static void main(String[] args) {
        CreadorDocumento creador;

        System.out.println("=== GENERADOR DE DOCUMENTOS ===");

        creador = new CreadorTexto();
        System.out.println("\nDocumento de texto plano:");
        creador.abrirDocumento();

        creador = new CreadorEnriquecido();
        System.out.println("\nDocumento enriquecido:");
        creador.abrirDocumento();
    }
}