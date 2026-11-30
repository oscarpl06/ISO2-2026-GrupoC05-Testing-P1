package es.uclm.iso2.aparcamiento.dominio;

import es.uclm.iso2.aparcamiento.dominio.excepciones.FechaNulaException;
import es.uclm.iso2.aparcamiento.dominio.excepciones.SalidaAnteriorAEntradaException;
import es.uclm.iso2.aparcamiento.dominio.excepciones.TicketInvalidoException;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Estancia en el aparcamiento: fecha/hora de entrada y de salida.
 *
 * <p>Es inmutable y siempre válida: el constructor rechaza fechas nulas y salidas
 * anteriores a la entrada, de modo que ningún objeto {@code Ticket} puede existir
 * en un estado incorrecto.</p>
 */
public final class Ticket {

    private final LocalDateTime entrada;
    private final LocalDateTime salida;

    /**
     * Crea un ticket validando sus datos.
     *
     * @param entrada fecha/hora de entrada
     * @param salida  fecha/hora de salida
     * @throws FechaNulaException               si alguna de las fechas es {@code null}
     * @throws SalidaAnteriorAEntradaException  si la salida es anterior a la entrada
     */
    public Ticket(LocalDateTime entrada, LocalDateTime salida) throws TicketInvalidoException {
        if (entrada == null) {
            throw new FechaNulaException("entrada");
        }
        if (salida == null) {
            throw new FechaNulaException("salida");
        }
        if (salida.isBefore(entrada)) {
            throw new SalidaAnteriorAEntradaException(entrada, salida);
        }
        this.entrada = entrada;
        this.salida = salida;
    }

    /**
     * @return fecha/hora de entrada
     */
    public LocalDateTime getEntrada() {
        return entrada;
    }

    /**
     * @return fecha/hora de salida
     */
    public LocalDateTime getSalida() {
        return salida;
    }

    /**
     * Duración de la estancia en minutos completos (los segundos sobrantes se descartan).
     *
     * @return minutos de estancia, siempre mayor o igual que 0
     */
    public long getMinutosEstancia() {
        return Duration.between(entrada, salida).toMinutes();
    }
}
