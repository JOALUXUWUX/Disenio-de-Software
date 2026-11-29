package documentos;

public class DocumentoTexto implements Documento {
    @Override
    public void abrir() {
        System.out.println("Abriendo documento de texto plano (.txt)...");
        System.out.println("Contenido: Este es un documento de texto simple.");
    }
}