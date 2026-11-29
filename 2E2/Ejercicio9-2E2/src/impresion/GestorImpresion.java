package impresion;

import java.util.*;

public class GestorImpresion {
    private static class InstanciaHolder {
        private static final GestorImpresion INSTANCIA = new GestorImpresion();
    }

    private final Queue<Documento> cola;
    private final List<Documento> procesados;
    private final Set<Integer> identificadores;
    private boolean finalizado;

    private GestorImpresion() {
        cola = new LinkedList<>();
        procesados = new ArrayList<>();
        identificadores = new HashSet<>();
        finalizado = false;
    }

    public static GestorImpresion getInstancia() {
        return InstanciaHolder.INSTANCIA;
    }

    public synchronized void encolarDocumento(Documento documento) {
        if (finalizado) {
            throw new IllegalStateException("La cola ya fue cerrada.");
        }
        if (documento == null || !identificadores.add(documento.getId())) {
            throw new IllegalArgumentException("Documento nulo o identificador duplicado.");
        }
        cola.offer(documento);
        System.out.println("Documento incorporado a la cola: " + documento);
        notifyAll();
    }

    public void procesarDocumentos() {
        while (true) {
            Documento documento;

            synchronized (this) {
                while (cola.isEmpty() && !finalizado) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                if (cola.isEmpty() && finalizado) {
                    return;
                }

                documento = cola.poll();
            }

            System.out.println("\n[IMPRIMIENDO] " + documento);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                synchronized (this) {
                    cola.add(documento);
                    notifyAll();
                }
                return;
            }

            synchronized (this) {
                procesados.add(documento);
                System.out.println("[IMPRESO] Documento #" + documento.getId());
            }
        }
    }

    public synchronized void finalizarEnvios() {
        finalizado = true;
        notifyAll();
    }

    public synchronized int getCantidadEnCola() {
        return cola.size();
    }

    public synchronized int getCantidadProcesados() {
        return procesados.size();
    }

    public synchronized List<Documento> getInforme() {
        return Collections.unmodifiableList(new ArrayList<>(procesados));
    }

    public synchronized void mostrarInforme() {
        System.out.println("\n========== INFORME DE IMPRESIÓN ==========");
        for (Documento documento : procesados) {
            System.out.println(documento);
        }
        System.out.println("------------------------------------------");
        System.out.println("Total de documentos procesados: " + procesados.size());
        System.out.println("Documentos pendientes: " + cola.size());
        System.out.println("==========================================");
    }
}