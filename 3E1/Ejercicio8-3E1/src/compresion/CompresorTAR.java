package compresion;

public class CompresorTAR implements Compresor {
    @Override
    public void comprimir(String archivo) {
        System.out.println("Comprimiendo archivo en formato TAR...");
        System.out.println("Archivo: " + archivo);
        System.out.println("Compresión TAR realizada correctamente.");
    }
}