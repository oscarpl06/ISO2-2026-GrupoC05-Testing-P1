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
 * Apartado 9.2 del paso 2: MC/DC reforzado con valores límite (MC-01 a MC-12).
 * Cada par de casos se diferencia en un minuto justo en la frontera de la condición.
 * Entrada 2026-12-02 10:00 en todos.
 */
@DisplayName("MC/DC reforzado (MC-01 a MC-12)")
class CalculadoraTarifaMcdcTest {

    private static final LocalDateTime ENTRADA = CasosInvalidos.ENTRADA;

    private final CalculadoraTarifa calculadora = new CalculadoraTarifaAparcamiento();

    @Test
    @DisplayName("MC-01: c1 = V (entrada null)")
    void mc01() {
        CasosInvalidos.entradaNula(calculadora);
    }

    @Test
    @DisplayName("MC-02: c1 = F, c2 = V (salida null)")
    void mc02() {
        CasosInvalidos.salidaNula(calculadora);
    }

    @Test
    @DisplayName("MC-03: c2 = F, c3 = V (salida 1 min antes)")
    void mc03() {
        CasosInvalidos.salidaAnterior(calculadora, ENTRADA.minusMinutes(1));
    }

    @ParameterizedTest(name = "{0}: +{1} min = {2} € ({3})")
    @CsvSource({
            "MC-04,    0,  0.00, c3 = F justo en el límite",
            "MC-05,   30,  0.00, c4 = V en el límite",
            "MC-06,   31,  0.05, c4 = F (par MC-05/MC-06)",
            "MC-07,  430, 20.00, c6 = F en el límite",
            "MC-08,  431, 20.00, c6 = V (par MC-07/MC-08)",
            "MC-09, 1439, 20.00, c5 = V en el límite",
            "MC-10, 1440, 20.00, c5 = F (par MC-09/MC-10)",
            "MC-11, 1840, 40.00, c6 = F con un día completo",
            "MC-12, 1841, 40.00, c6 = V con un día completo (par MC-11/MC-12)"
    })
    void casosLimite(String id, long minutos, BigDecimal esperado, String demuestra) throws TicketInvalidoException {
        assertEquals(esperado, calculadora.calcularCoste(ENTRADA, ENTRADA.plusMinutes(minutos)), id + ": " + demuestra);
    }
}
