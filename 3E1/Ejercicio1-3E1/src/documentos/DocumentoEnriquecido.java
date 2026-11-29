package documentos;

public class DocumentoEnriquecido implements Documento {
    @Override
    public void abrir() {
        System.out.println("Abriendo documento enriquecido (.rtf)...");
        System.out.println("Contenido: Este documento permite utilizar negritas, cursivas y otros formatos.");
    }
}