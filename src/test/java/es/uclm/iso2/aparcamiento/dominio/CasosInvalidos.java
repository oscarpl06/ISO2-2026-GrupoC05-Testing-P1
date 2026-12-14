package es.uclm.iso2.aparcamiento.dominio;

import es.uclm.iso2.aparcamiento.dominio.excepciones.FechaNulaException;
import es.uclm.iso2.aparcamiento.dominio.excepciones.SalidaAnteriorAEntradaException;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Casos con valores inválidos del diseño del paso 2 (EU-01 a EU-04). Se prueban
 * aparte porque la primera excepción tapa al resto de valores; los reutilizan
 * los conjuntos Each Use, pairwise, decisiones y MC/DC.
 */
final class CasosInvalidos {

    static final LocalDateTime ENTRADA = LocalDateTime.of(2026, 12, 2, 10, 0, 0);

    private CasosInvalidos() {
    }

    /** entrada null → FechaNulaException con campo "entrada". */
    static void entradaNula(CalculadoraTarifa calculadora) {
        FechaNulaException e = assertThrows(FechaNulaException.class,
                () -> calculadora.calcularCoste(null, ENTRADA));
        assertEquals("entrada", e.getCampo());
        assertEquals("La fecha/hora de entrada no puede ser nula", e.getMessage());
    }

    /** salida null → FechaNulaException con campo "salida". */
    static void salidaNula(CalculadoraTarifa calculadora) {
        FechaNulaException e = assertThrows(FechaNulaException.class,
                () -> calculadora.calcularCoste(ENTRADA, null));
        assertEquals("salida", e.getCampo());
        assertEquals("La fecha/hora de salida no puede ser nula", e.getMessage());
    }

    /** salida anterior a la entrada → SalidaAnteriorAEntradaException. */
    static void salidaAnterior(CalculadoraTarifa calculadora, LocalDateTime salida) {
        SalidaAnteriorAEntradaException e = assertThrows(SalidaAnteriorAEntradaException.class,
                () -> calculadora.calcularCoste(ENTRADA, salida));
        assertEquals(ENTRADA, e.getEntrada());
        assertEquals(salida, e.getSalida());
        assertEquals("La salida (" + salida + ") es anterior a la entrada (" + ENTRADA + ")", e.getMessage());
    }
}
