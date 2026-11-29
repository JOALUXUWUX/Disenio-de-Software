package compresion;

public class CompresorGZ implements Compresor {
    @Override
    public void comprimir(String archivo) {
        System.out.println("Comprimiendo archivo en formato GZ...");
        System.out.println("Archivo: " + archivo);
        System.out.println("Compresión GZ realizada correctamente.");
    }
}