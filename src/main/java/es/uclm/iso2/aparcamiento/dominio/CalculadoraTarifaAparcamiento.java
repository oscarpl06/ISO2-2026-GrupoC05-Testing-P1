package es.uclm.iso2.aparcamiento.dominio;

import es.uclm.iso2.aparcamiento.dominio.excepciones.TicketInvalidoException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

/**
 * Tarifa del aparcamiento (enunciado ET.02.02).
 *
 * <ul>
 *   <li>Los primeros {@value #MINUTOS_GRATIS} minutos de la estancia son gratis.</li>
 *   <li>A partir de ahí se cobra a 0,05 € el minuto.</li>
 *   <li>Cada día (bloque de 24 h contado desde la entrada) cuesta como máximo 20 €.</li>
 * </ul>
 */
public class CalculadoraTarifaAparcamiento implements CalculadoraTarifa {

    /** Minutos gratuitos al comienzo de la estancia. */
    public static final long MINUTOS_GRATIS = 30;

    /** Minutos que forman un día de estancia. */
    public static final long MINUTOS_POR_DIA = 24 * 60;

    /** Precio de cada minuto de pago. */
    public static final BigDecimal PRECIO_MINUTO = new BigDecimal("0.05");

    /** Importe máximo que se cobra por cada día de estancia. */
    public static final BigDecimal TOPE_DIARIO = new BigDecimal("20.00");

    private static final int DECIMALES = 2;

    /**
     * Calcula el coste total de la estancia entre {@code entrada} y {@code salida}.
     *
     * <p>Se cobran {@link #TOPE_DIARIO} por cada día completo y, para el último día
     * (incompleto), 0,05 € por minuto hasta un máximo de {@link #TOPE_DIARIO}. Los
     * {@value #MINUTOS_GRATIS} minutos gratis solo se descuentan si la estancia dura
     * menos de un día. Los segundos no se cobran.</p>
     *
     * @param entrada fecha/hora del ticket de entrada
     * @param salida  fecha/hora del ticket de salida
     * @return coste en euros, con dos decimales
     * @throws TicketInvalidoException si alguna fecha es nula o la salida es anterior a la entrada
     */
    @Override
    public BigDecimal calcularCoste(LocalDateTime entrada, LocalDateTime salida) throws TicketInvalidoException {
        long minutos = new Ticket(entrada, salida).getMinutosEstancia();

        // Regla 1: los primeros 30 minutos son gratis.
        if (minutos <= MINUTOS_GRATIS) {
            return BigDecimal.ZERO.setScale(DECIMALES);
        }

        long diasCompletos = minutos / MINUTOS_POR_DIA;
        long minutosDePago = minutos % MINUTOS_POR_DIA;
        if (diasCompletos == 0) {
            minutosDePago -= MINUTOS_GRATIS;
        }

        // Regla 2: 0,05 € por minuto de pago.
        BigDecimal costeUltimoDia = PRECIO_MINUTO.multiply(BigDecimal.valueOf(minutosDePago));

        // Regla 3: como máximo 20 € por día.
        if (costeUltimoDia.compareTo(TOPE_DIARIO) > 0) {
            costeUltimoDia = TOPE_DIARIO;
        }

        BigDecimal costeDiasCompletos = TOPE_DIARIO.multiply(BigDecimal.valueOf(diasCompletos));
        return costeDiasCompletos.add(costeUltimoDia).setScale(DECIMALES, RoundingMode.HALF_UP);
    }
}
