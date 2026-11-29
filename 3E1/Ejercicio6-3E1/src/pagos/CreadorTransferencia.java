package pagos;
public class CreadorTransferencia extends CreadorPasarela {
    @Override
    public PasarelaPago crearPasarela() {
        return new PagoTransferencia();
    }
}