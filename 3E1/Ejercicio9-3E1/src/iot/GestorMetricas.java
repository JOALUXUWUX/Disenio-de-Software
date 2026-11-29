package iot;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.LongAdder;

public class GestorMetricas {
    private final ConcurrentMap<String, LongAdder> inicializaciones = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, LongAdder> exitosas = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, LongAdder> fallidas = new ConcurrentHashMap<>();
    private final ConcurrentMap<String, EstadoConexion> estados = new ConcurrentHashMap<>();

    public void registrar(String protocolo, EstadoConexion estado) {
        inicializaciones.computeIfAbsent(protocolo, k -> new LongAdder()).increment();
        estados.put(protocolo, estado);

        if (estado == EstadoConexion.CONECTADO) {
            exitosas.computeIfAbsent(protocolo, k -> new LongAdder()).increment();
        } else {
            fallidas.computeIfAbsent(protocolo, k -> new LongAdder()).increment();
        }
    }

    public void mostrarMetricas() {
        System.out.println("\n========== MÉTRICAS DE CONEXIÓN ==========");

        inicializaciones.forEach((protocolo, cantidad) -> {
            long total = cantidad.sum();
            long correctas = exitosas.getOrDefault(protocolo, new LongAdder()).sum();
            long errores = fallidas.getOrDefault(protocolo, new LongAdder()).sum();

            System.out.println("\nProtocolo: " + protocolo);
            System.out.println("Inicializaciones: " + total);
            System.out.println("Exitosas: " + correctas);
            System.out.println("Fallidas: " + errores);
            System.out.println("Estado registrado: " + estados.get(protocolo));
        });

        System.out.println("==========================================");
    }
}