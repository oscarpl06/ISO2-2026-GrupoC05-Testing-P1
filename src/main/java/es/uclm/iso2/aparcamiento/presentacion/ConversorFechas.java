package es.uclm.iso2.aparcamiento.presentacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Convierte entre texto y fecha/hora con el formato {@value #PATRON_LEGIBLE}.
 */
public class ConversorFechas {

    /** Patrón de fecha/hora que se pide al usuario. */
    public static final String PATRON = "dd/MM/uuuu HH:mm";

    /** Patrón que se muestra al usuario ("aaaa" = año). */
    public static final String PATRON_LEGIBLE = "dd/MM/aaaa HH:mm";

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern(PATRON).withResolverStyle(ResolverStyle.STRICT);

    /**
     * Convierte un texto en fecha/hora.
     *
     * @param texto texto con el formato {@value #PATRON}
     * @return la fecha/hora correspondiente
     * @throws FormatoFechaInvalidoException si el texto no tiene el formato esperado o la fecha no existe
     */
    public LocalDateTime aFecha(String texto) throws FormatoFechaInvalidoException {
        try {
            return LocalDateTime.parse(texto, FORMATO);
        } catch (DateTimeParseException e) {
            throw new FormatoFechaInvalidoException(texto, PATRON_LEGIBLE);
        }
    }

    /**
     * Convierte una fecha/hora en texto.
     *
     * @param fecha fecha/hora a convertir
     * @return el texto con el formato {@value #PATRON}
     */
    public String aTexto(LocalDateTime fecha) {
        return FORMATO.format(fecha);
    }
}
