package sensores;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.LongAdder;

public class GestorSensores {
    private final RegistroFactorias registro;
    private final ConcurrentMap<String, SensorAmbiental> sensores =
            new ConcurrentHashMap<>();
    private final ConcurrentMap<String, ConectorProtocolo> conectores =
            new ConcurrentHashMap<>();

    private final LongAdder inicializacionesExitosas = new LongAdder();
    private final LongAdder inicializacionesFallidas = new LongAdder();
    private final LongAdder lecturasRealizadas = new LongAdder();

    public GestorSensores(RegistroFactorias registro) {
        this.registro = registro;
    }

    public void registrarSensor(ConfiguracionSensor configuracion) throws IOException {
        String id = configuracion.getIdentificador();

        if (sensores.containsKey(id)) {
            throw new IllegalStateException("Ya existe un sensor con ese identificador.");
        }

        CreadorConector creador = registro.obtener(configuracion.getProtocolo());

        try {
            ConectorProtocolo conector =
                    creador.crearConectorConfigurado(configuracion);

            SensorAmbiental sensor = new SensorAmbiental(configuracion, conector);

            SensorAmbiental sensorExistente = sensores.putIfAbsent(id, sensor);

            if (sensorExistente != null) {
                conector.cerrar();
                throw new IllegalStateException(
                        "Ya existe un sensor con el identificador " + id
                );
            }

            conectores.put(id, conector);
            inicializacionesExitosas.increment();
            System.out.println("Sensor " + id + " registrado correctamente.");
        } catch (IOException e) {
            inicializacionesFallidas.increment();
            throw e;
        }
    }

    public double leerSensor(String identificador) throws IOException {
        Sensor sensor = sensores.get(identificador);

        if (sensor == null) {
            throw new IllegalArgumentException("No existe el sensor indicado.");
        }

        double dato = sensor.leerDato();
        lecturasRealizadas.increment();
        return dato;
    }

    public EstadoConexion consultarEstado(String identificador) {
        ConectorProtocolo conector = conectores.get(identificador);

        if (conector == null) {
            throw new IllegalArgumentException("No existe el sensor indicado.");
        }

        return conector.getEstado();
    }

    public void mostrarMetricas() {
        System.out.println("\n===== MÉTRICAS DEL SISTEMA =====");
        System.out.println("Sensores registrados: " + sensores.size());
        System.out.println("Inicializaciones exitosas: " + inicializacionesExitosas.sum());
        System.out.println("Inicializaciones fallidas: " + inicializacionesFallidas.sum());
        System.out.println("Lecturas realizadas: " + lecturasRealizadas.sum());
        System.out.println("================================");
    }

    public void cerrarTodos() {
        conectores.forEach((id, conector) -> conector.cerrar());
        conectores.clear();
        sensores.clear();
        System.out.println("Todos los conectores fueron cerrados.");
    }
}