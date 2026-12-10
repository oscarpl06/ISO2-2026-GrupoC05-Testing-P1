package es.uclm.iso2.aparcamiento.dominio;

import es.uclm.iso2.aparcamiento.dominio.excepciones.TicketInvalidoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Apartados 8 y 9.1 del paso 2: cobertura de decisiones (CD-01 a CD-06).
 * Cada decisión D1..D6 toma los valores verdadero y falso. Como todas las
 * decisiones tienen una sola condición, este conjunto también cumple MC/DC mínimo.
 */
@DisplayName("Cobertura de decisiones y MC/DC mínimo (CD-01 a CD-06)")
class CalculadoraTarifaDecisionesTest {

    private static final LocalDateTime ENTRADA = CasosInvalidos.ENTRADA;

    private final CalculadoraTarifa calculadora = new CalculadoraTarifaAparcamiento();

    @Test
    @DisplayName("CD-01: D1 = V (entrada null)")
    void cd01() {
        CasosInvalidos.entradaNula(calculadora);
    }

    @Test
    @DisplayName("CD-02: D1 = F, D2 = V (salida null)")
    void cd02() {
        CasosInvalidos.salidaNula(calculadora);
    }

    @Test
    @DisplayName("CD-03: D2 = F, D3 = V (salida 1 h antes)")
    void cd03() {
        CasosInvalidos.salidaAnterior(calculadora, ENTRADA.minusHours(1));
    }

    @Test
    @DisplayName("CD-04: D3 = F, D4 = V (20 min → 0,00 €)")
    void cd04() throws TicketInvalidoException {
        assertEquals(new BigDecimal("0.00"), calculadora.calcularCoste(ENTRADA, ENTRADA.plusMinutes(20)));
    }

    @Test
    @DisplayName("CD-05: D4 = F, D5 = V, D6 = F (60 min → 1,50 €)")
    void cd05() throws TicketInvalidoException {
        assertEquals(new BigDecimal("1.50"), calculadora.calcularCoste(ENTRADA, ENTRADA.plusMinutes(60)));
    }

    @Test
    @DisplayName("CD-06: D5 = F, D6 = V (1 día + 480 min → 40,00 €)")
    void cd06() throws TicketInvalidoException {
        assertEquals(new BigDecimal("40.00"),
                calculadora.calcularCoste(ENTRADA, LocalDateTime.of(2026, 12, 3, 18, 0)));
    }
}
