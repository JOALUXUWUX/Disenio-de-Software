
package insumos;

public class SectorHospital {
    private final String nombre;
    private final RegistroInsumos registro;

    public SectorHospital(String nombre) {
        this.nombre = nombre;
        this.registro = RegistroInsumos.getInstancia();
    }

    public void registrarEntrada(String codigo, int cantidad) {
        registro.registrarEntrada(codigo, cantidad, nombre);
    }

    public void registrarSalida(String codigo, int cantidad) {
        registro.registrarSalida(codigo, cantidad, nombre);
    }

    public void consultarSaldo(String codigo) {
        int saldo = registro.consultarSaldo(codigo);
        System.out.println(nombre + " consulta " + codigo + ": " + saldo + " unidades disponibles.");
    }

    public String getNombre() {
        return nombre;
    }
}
