
package insumos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroInsumos {
    private static RegistroInsumos instancia;
    private final List<Movimiento> historial;

    private RegistroInsumos() {
        historial = new ArrayList<>();
        System.out.println("Registro central de insumos creado.");
    }

    public static synchronized RegistroInsumos getInstancia() {
        if (instancia == null) {
            instancia = new RegistroInsumos();
        }
        return instancia;
    }

    public synchronized void registrarEntrada(String codigo, int cantidad, String sector) {
        validarDatos(codigo, cantidad, sector);

        Movimiento movimiento = new Movimiento(
                codigo,
                Movimiento.TipoMovimiento.ENTRADA,
                cantidad,
                sector
        );

        historial.add(movimiento);
        System.out.println("Entrada registrada: " + codigo + " | Cantidad: " + cantidad);
    }

    public synchronized void registrarSalida(String codigo, int cantidad, String sector) {
        validarDatos(codigo, cantidad, sector);

        int saldo = calcularSaldo(codigo);

        if (cantidad > saldo) {
            throw new IllegalArgumentException(
                    "Stock insuficiente para " + codigo
                            + ". Disponible: " + saldo
            );
        }

        Movimiento movimiento = new Movimiento(
                codigo,
                Movimiento.TipoMovimiento.SALIDA,
                cantidad,
                sector
        );

        historial.add(movimiento);
        System.out.println("Salida registrada: " + codigo + " | Cantidad: " + cantidad);
    }

    private void validarDatos(String codigo, int cantidad, String sector) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo del insumo no puede estar vacio.");
        }

        if (sector == null || sector.isBlank()) {
            throw new IllegalArgumentException("El sector no puede estar vacio.");
        }

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva.");
        }
    }

    private int calcularSaldo(String codigo) {
        int saldo = 0;

        for (Movimiento movimiento : historial) {
            if (movimiento.getCodigoInsumo().equalsIgnoreCase(codigo)) {
                if (movimiento.getTipo() == Movimiento.TipoMovimiento.ENTRADA) {
                    saldo += movimiento.getCantidad();
                } else {
                    saldo -= movimiento.getCantidad();
                }
            }
        }

        return saldo;
    }

    public synchronized int consultarSaldo(String codigo) {
        return calcularSaldo(codigo);
    }

    public synchronized List<Movimiento> getHistorial() {
        return Collections.unmodifiableList(new ArrayList<>(historial));
    }

    public synchronized List<Movimiento> filtrarPorInsumo(String codigo) {
        List<Movimiento> resultado = new ArrayList<>();

        for (Movimiento movimiento : historial) {
            if (movimiento.getCodigoInsumo().equalsIgnoreCase(codigo)) {
                resultado.add(movimiento);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public synchronized List<Movimiento> filtrarPorSector(String sector) {
        List<Movimiento> resultado = new ArrayList<>();

        for (Movimiento movimiento : historial) {
            if (movimiento.getSector().equalsIgnoreCase(sector)) {
                resultado.add(movimiento);
            }
        }

        return Collections.unmodifiableList(resultado);
    }

    public synchronized void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL COMPLETO ---");

        for (Movimiento movimiento : historial) {
            System.out.println(movimiento);
        }
    }
}
