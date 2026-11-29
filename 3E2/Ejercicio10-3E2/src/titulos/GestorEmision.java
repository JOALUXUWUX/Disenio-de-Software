package titulos;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class GestorEmision {
    private final RegistroCreadores registro;
    private final ValidadorIdentidad validadorIdentidad;
    private final ValidadorLegal validadorLegal;
    private final CodigoNotarial generadorCodigo;
    private final ServicioFirmaDigital servicioFirma;

    private final ConcurrentMap<String, EstadoEmision> estados =
            new ConcurrentHashMap<>();

    private final ConcurrentMap<String, TituloPropiedad> titulos =
            new ConcurrentHashMap<>();

    public GestorEmision(RegistroCreadores registro,
                         ValidadorIdentidad validadorIdentidad,
                         ValidadorLegal validadorLegal,
                         CodigoNotarial generadorCodigo,
                         ServicioFirmaDigital servicioFirma) {
        this.registro = registro;
        this.validadorIdentidad = validadorIdentidad;
        this.validadorLegal = validadorLegal;
        this.generadorCodigo = generadorCodigo;
        this.servicioFirma = servicioFirma;
    }

    public TituloPropiedad emitir(SolicitudTitulo solicitud) {
        String id = solicitud.getIdSolicitud();

        EstadoEmision anterior = estados.putIfAbsent(
                id, EstadoEmision.PENDIENTE
        );

        if (anterior != null) {
            throw new IllegalStateException(
                    "La solicitud ya fue procesada o está en proceso."
            );
        }

        estados.put(id, EstadoEmision.VALIDANDO);

        try {
            CreadorTitulo creador =
                    registro.obtener(solicitud.getJurisdiccion());

            TituloPropiedad titulo = creador.emitir(
                    solicitud,
                    validadorIdentidad,
                    validadorLegal,
                    generadorCodigo,
                    servicioFirma
            );

            titulos.put(id, titulo);
            estados.put(id, EstadoEmision.EMITIDO);

            return titulo;

        } catch (IllegalArgumentException e) {
            estados.put(id, EstadoEmision.RECHAZADO);
            throw e;

        } catch (RuntimeException e) {
            estados.put(id, EstadoEmision.ERROR);
            throw e;
        }
    }

    public EstadoEmision consultarEstado(String idSolicitud) {
        EstadoEmision estado = estados.get(idSolicitud);

        if (estado == null) {
            throw new IllegalArgumentException(
                    "No existe una solicitud con ese identificador."
            );
        }

        return estado;
    }

    public boolean verificarTitulo(String idSolicitud) {
        TituloPropiedad titulo = titulos.get(idSolicitud);

        if (titulo == null) {
            throw new IllegalArgumentException(
                    "No existe un título emitido para esa solicitud."
            );
        }

        return titulo.verificarIntegridad(servicioFirma);
    }

    public TituloPropiedad obtenerTitulo(String idSolicitud) {
        TituloPropiedad titulo = titulos.get(idSolicitud);

        if (titulo == null) {
            throw new IllegalArgumentException(
                    "No existe un título emitido para esa solicitud."
            );
        }

        return titulo;
    }
}