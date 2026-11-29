package pagos;
public class CreadorTarjeta extends CreadorPasarela {
    @Override
    public PasarelaPago crearPasarela() {
        return new PagoTarjeta();
    }
}