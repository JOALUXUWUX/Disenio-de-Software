package envios;

public class CreadorRetiro extends CreadorEnvio {

    @Override
    protected ServicioTransporte crearServicio() {
        return new RetiroSucursal();
    }

    @Override
    protected void validarDestino(DatosEnvio datos) {
        if (!datos.isSucursalDisponible()) {
            throw new IllegalArgumentException("No hay una sucursal disponible para retirar el pedido.");
        }
    }
}