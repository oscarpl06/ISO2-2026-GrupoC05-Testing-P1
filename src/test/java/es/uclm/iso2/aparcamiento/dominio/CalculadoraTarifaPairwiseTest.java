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
 * Apartado 7 del paso 2: conjunto pairwise reformulado (58 casos).
 * Los 4 valores inválidos van aparte (EU-01 a EU-04) y los 54 casos PW combinan
 * entrada (3 valores) × minutos (18 valores) × segundos sobrantes (0 s / 59 s).
 */
@DisplayName("Pairwise (EU-01 a EU-04 + PW-01 a PW-54)")
class CalculadoraTarifaPairwiseTest {

    private final CalculadoraTarifa calculadora = new CalculadoraTarifaAparcamiento();

    @Test
    @DisplayName("Inválido EU-01: entrada null")
    void entradaNula() {
        CasosInvalidos.entradaNula(calculadora);
    }

    @Test
    @DisplayName("Inválido EU-02: salida null")
    void salidaNula() {
        CasosInvalidos.salidaNula(calculadora);
    }

    @Test
    @DisplayName("Inválido EU-03: salida 1 s antes")
    void salidaUnSegundoAntes() {
        CasosInvalidos.salidaAnterior(calculadora, LocalDateTime.of(2026, 12, 2, 9, 59, 59));
    }

    @Test
    @DisplayName("Inválido EU-04: salida 1 min antes")
    void salidaUnMinutoAntes() {
        CasosInvalidos.salidaAnterior(calculadora, LocalDateTime.of(2026, 12, 2, 9, 59, 0));
    }

    @ParameterizedTest(name = "{0}: {1} → {2} ({3} min) = {4} €")
    @CsvSource({
            "PW-01, 2026-12-02T10:00, 2026-12-02T10:00:00,      0,    0.00",
            "PW-02, 2024-02-29T23:50, 2024-02-29T23:50:59,      0,    0.00",
            "PW-03, 2026-12-31T23:45, 2026-12-31T23:45:00,      0,    0.00",
            "PW-04, 2026-12-02T10:00, 2026-12-02T10:01:59,      1,    0.00",
            "PW-05, 2024-02-29T23:50, 2024-02-29T23:51:00,      1,    0.00",
            "PW-06, 2026-12-31T23:45, 2026-12-31T23:46:59,      1,    0.00",
            "PW-07, 2026-12-02T10:00, 2026-12-02T10:15:00,     15,    0.00",
            "PW-08, 2024-02-29T23:50, 2024-03-01T00:05:59,     15,    0.00",
            "PW-09, 2026-12-31T23:45, 2027-01-01T00:00:00,     15,    0.00",
            "PW-10, 2026-12-02T10:00, 2026-12-02T10:30:59,     30,    0.00",
            "PW-11, 2024-02-29T23:50, 2024-03-01T00:20:00,     30,    0.00",
            "PW-12, 2026-12-31T23:45, 2027-01-01T00:15:59,     30,    0.00",
            "PW-13, 2026-12-02T10:00, 2026-12-02T10:31:00,     31,    0.05",
            "PW-14, 2024-02-29T23:50, 2024-03-01T00:21:59,     31,    0.05",
            "PW-15, 2026-12-31T23:45, 2027-01-01T00:16:00,     31,    0.05",
            "PW-16, 2026-12-02T10:00, 2026-12-02T10:32:59,     32,    0.10",
            "PW-17, 2024-02-29T23:50, 2024-03-01T00:22:00,     32,    0.10",
            "PW-18, 2026-12-31T23:45, 2027-01-01T00:17:59,     32,    0.10",
            "PW-19, 2026-12-02T10:00, 2026-12-02T17:09:00,    429,   19.95",
            "PW-20, 2024-02-29T23:50, 2024-03-01T06:59:59,    429,   19.95",
            "PW-21, 2026-12-31T23:45, 2027-01-01T06:54:00,    429,   19.95",
            "PW-22, 2026-12-02T10:00, 2026-12-02T17:10:59,    430,   20.00",
            "PW-23, 2024-02-29T23:50, 2024-03-01T07:00:00,    430,   20.00",
            "PW-24, 2026-12-31T23:45, 2027-01-01T06:55:59,    430,   20.00",
            "PW-25, 2026-12-02T10:00, 2026-12-02T17:11:00,    431,   20.00",
            "PW-26, 2024-02-29T23:50, 2024-03-01T07:01:59,    431,   20.00",
            "PW-27, 2026-12-31T23:45, 2027-01-01T06:56:00,    431,   20.00",
            "PW-28, 2026-12-02T10:00, 2026-12-03T09:59:59,   1439,   20.00",
            "PW-29, 2024-02-29T23:50, 2024-03-01T23:49:00,   1439,   20.00",
            "PW-30, 2026-12-31T23:45, 2027-01-01T23:44:59,   1439,   20.00",
            "PW-31, 2026-12-02T10:00, 2026-12-03T10:00:00,   1440,   20.00",
            "PW-32, 2024-02-29T23:50, 2024-03-01T23:50:59,   1440,   20.00",
            "PW-33, 2026-12-31T23:45, 2027-01-01T23:45:00,   1440,   20.00",
            "PW-34, 2026-12-02T10:00, 2026-12-03T10:01:59,   1441,   20.05",
            "PW-35, 2024-02-29T23:50, 2024-03-01T23:51:00,   1441,   20.05",
            "PW-36, 2026-12-31T23:45, 2027-01-01T23:46:59,   1441,   20.05",
            "PW-37, 2026-12-02T10:00, 2026-12-03T16:40:00,   1840,   40.00",
            "PW-38, 2024-02-29T23:50, 2024-03-02T06:30:59,   1840,   40.00",
            "PW-39, 2026-12-31T23:45, 2027-01-02T06:25:00,   1840,   40.00",
            "PW-40, 2026-12-02T10:00, 2026-12-03T16:41:59,   1841,   40.00",
            "PW-41, 2024-02-29T23:50, 2024-03-02T06:31:00,   1841,   40.00",
            "PW-42, 2026-12-31T23:45, 2027-01-02T06:26:59,   1841,   40.00",
            "PW-43, 2026-12-02T10:00, 2026-12-04T09:59:00,   2879,   40.00",
            "PW-44, 2024-02-29T23:50, 2024-03-02T23:49:59,   2879,   40.00",
            "PW-45, 2026-12-31T23:45, 2027-01-02T23:44:00,   2879,   40.00",
            "PW-46, 2026-12-02T10:00, 2026-12-04T10:00:59,   2880,   40.00",
            "PW-47, 2024-02-29T23:50, 2024-03-02T23:50:00,   2880,   40.00",
            "PW-48, 2026-12-31T23:45, 2027-01-02T23:45:59,   2880,   40.00",
            "PW-49, 2026-12-02T10:00, 2027-01-01T10:00:00,  43200,  600.00",
            "PW-50, 2024-02-29T23:50, 2024-03-30T23:50:59,  43200,  600.00",
            "PW-51, 2026-12-31T23:45, 2027-01-30T23:45:00,  43200,  600.00",
            "PW-52, 2026-12-02T10:00, 2027-12-02T10:00:59, 525600, 7300.00",
            "PW-53, 2024-02-29T23:50, 2025-02-28T23:50:00, 525600, 7300.00",
            "PW-54, 2026-12-31T23:45, 2027-12-31T23:45:59, 525600, 7300.00"
    })
    void casosValidos(String id, LocalDateTime entrada, LocalDateTime salida, long minutos, BigDecimal esperado)
            throws TicketInvalidoException {
        assertEquals(minutos, new Ticket(entrada, salida).getMinutosEstancia(), id + ": minutos de estancia");
        assertEquals(esperado, calculadora.calcularCoste(entrada, salida), id + ": coste");
    }
}
