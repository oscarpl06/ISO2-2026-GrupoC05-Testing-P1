package es.uclm.iso2.aparcamiento.dominio;

import es.uclm.iso2.aparcamiento.dominio.excepciones.TicketInvalidoException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Calcula el coste de una estancia en el aparcamiento.
 *
 * <p>Es una interfaz para que la interfaz de usuario dependa de la abstracción y no
 * de una tarifa concreta (principio de inversión de dependencias).</p>
 */
public interface CalculadoraTarifa {

    /**
     * Calcula el coste total de una estancia.
     *
     * @param entrada fecha/hora del ticket de entrada
     * @param salida  fecha/hora del ticket de salida
     * @return coste en euros, con dos decimales
     * @throws TicketInvalidoException si alguna fecha es nula o la salida es anterior a la entrada
     */
    BigDecimal calcularCoste(LocalDateTime entrada, LocalDateTime salida) throws TicketInvalidoException;
}
