package es.uclm.iso2.aparcamiento.dominio.excepciones;

import java.time.LocalDateTime;

/**
 * Se lanza cuando la fecha/hora de salida es anterior a la de entrada.
 */
public class SalidaAnteriorAEntradaException extends TicketInvalidoException {

    private static final long serialVersionUID = 1L;

    /** Fecha/hora de entrada del ticket rechazado. */
    private final LocalDateTime entrada;

    /** Fecha/hora de salida del ticket rechazado. */
    private final LocalDateTime salida;

    /**
     * @param entrada fecha/hora de entrada
     * @param salida  fecha/hora de salida, anterior a la entrada
     */
    public SalidaAnteriorAEntradaException(LocalDateTime entrada, LocalDateTime salida) {
        super("La salida (" + salida + ") es anterior a la entrada (" + entrada + ")");
        this.entrada = entrada;
        this.salida = salida;
    }

    /**
     * @return fecha/hora de entrada del ticket rechazado
     */
    public LocalDateTime getEntrada() {
        return entrada;
    }

    /**
     * @return fecha/hora de salida del ticket rechazado
     */
    public LocalDateTime getSalida() {
        return salida;
    }
}
