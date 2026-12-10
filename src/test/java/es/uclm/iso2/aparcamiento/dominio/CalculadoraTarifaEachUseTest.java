package es.uclm.iso2.aparcamiento.dominio;

import es.uclm.iso2.aparcamiento.dominio.excepciones.TicketInvalidoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Apartado 6 del paso 2: conjunto Each Use (EU-01 a EU-24).
 * Cada valor de prueba de entrada, salida y minutos aparece al menos una vez.
 */
@DisplayName("Each Use (EU-01 a EU-24)")
class CalculadoraTarifaEachUseTest {

    private final CalculadoraTarifa calculadora = new CalculadoraTarifaAparcamiento();

    @Test
    @DisplayName("EU-01: entrada null → FechaNulaException(entrada)")
    void eu01EntradaNula() {
        CasosInvalidos.entradaNula(calculadora);
    }

    @Test
    @DisplayName("EU-02: salida null → FechaNulaException(salida)")
    void eu02SalidaNula() {
        CasosInvalidos.salidaNula(calculadora);
    }

    @Test
    @DisplayName("EU-03: salida 1 s antes → SalidaAnteriorAEntradaException")
    void eu03SalidaUnSegundoAntes() {
        CasosInvalidos.salidaAnterior(calculadora, LocalDateTime.of(2026, 12, 2, 9, 59, 59));
    }

    @Test
    @DisplayName("EU-04: salida 1 min antes → SalidaAnteriorAEntradaException")
    void eu04SalidaUnMinutoAntes() {
        CasosInvalidos.salidaAnterior(calculadora, LocalDateTime.of(2026, 12, 2, 9, 59, 0));
    }

    @ParameterizedTest(name = "{0}: {1} → {2} ({3} min) = {4} €")
    @CsvSource({
            "EU-05, 2026-12-02T10:00:00, 2026-12-02T10:00:00,      0,    0.00",
            "EU-06, 2026-12-02T10:00:00, 2026-12-02T10:00:59,      0,    0.00",
            "EU-07, 2026-12-02T10:00:00, 2026-12-02T10:01:00,      1,    0.00",
            "EU-08, 2026-12-02T10:00:00, 2026-12-02T10:15:00,     15,    0.00",
            "EU-09, 2026-12-02T10:00:00, 2026-12-02T10:30:00,     30,    0.00",
            "EU-10, 2026-12-02T10:00:00, 2026-12-02T10:30:59,     30,    0.00",
            "EU-11, 2026-12-02T10:00:00, 2026-12-02T10:31:00,     31,    0.05",
            "EU-12, 2024-02-29T23:50:00, 2024-03-01T00:22:00,     32,    0.10",
            "EU-13, 2026-12-02T10:00:00, 2026-12-02T17:09:00,    429,   19.95",
            "EU-14, 2026-12-02T10:00:00, 2026-12-02T17:10:00,    430,   20.00",
            "EU-15, 2026-12-02T10:00:00, 2026-12-02T17:11:00,    431,   20.00",
            "EU-16, 2026-12-02T10:00:00, 2026-12-03T09:59:00,   1439,   20.00",
            "EU-17, 2026-12-31T23:45:00, 2027-01-01T23:45:00,   1440,   20.00",
            "EU-18, 2026-12-02T10:00:00, 2026-12-03T10:01:00,   1441,   20.05",
            "EU-19, 2026-12-02T10:00:00, 2026-12-03T16:40:00,   1840,   40.00",
            "EU-20, 2026-12-02T10:00:00, 2026-12-03T16:41:00,   1841,   40.00",
            "EU-21, 2026-12-02T10:00:00, 2026-12-04T09:59:00,   2879,   40.00",
            "EU-22, 2026-12-02T10:00:00, 2026-12-04T10:00:00,   2880,   40.00",
            "EU-23, 2026-12-02T10:00:00, 2027-01-01T10:00:00,  43200,  600.00",
            "EU-24, 2026-12-02T10:00:00, 2027-12-02T10:00:00, 525600, 7300.00"
    })
    void casosValidos(String id, LocalDateTime entrada, LocalDateTime salida, long minutos, BigDecimal esperado)
            throws TicketInvalidoException {
        assertEquals(minutos, new Ticket(entrada, salida).getMinutosEstancia(), id + ": minutos de estancia");
        assertEquals(esperado, calculadora.calcularCoste(entrada, salida), id + ": coste");
    }
}
