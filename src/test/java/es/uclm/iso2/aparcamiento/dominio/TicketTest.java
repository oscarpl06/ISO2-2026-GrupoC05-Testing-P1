package es.uclm.iso2.aparcamiento.dominio;

import es.uclm.iso2.aparcamiento.dominio.excepciones.FechaNulaException;
import es.uclm.iso2.aparcamiento.dominio.excepciones.SalidaAnteriorAEntradaException;
import es.uclm.iso2.aparcamiento.dominio.excepciones.TicketInvalidoException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unidad de prueba Ticket (apartado 2 del paso 2): constructor, getters,
 * minutos de estancia y mensajes de las excepciones.
 */
@DisplayName("Ticket")
class TicketTest {

    private static final LocalDateTime ENTRADA = LocalDateTime.of(2026, 12, 2, 10, 0);

    @Test
    @DisplayName("Guarda la entrada y la salida")
    void getters() throws TicketInvalidoException {
        LocalDateTime salida = ENTRADA.plusMinutes(45);
        Ticket ticket = new Ticket(ENTRADA, salida);
        assertEquals(ENTRADA, ticket.getEntrada());
        assertEquals(salida, ticket.getSalida());
        assertEquals(45, ticket.getMinutosEstancia());
    }

    @Test
    @DisplayName("Los segundos sobrantes no cuentan como minuto")
    void truncaSegundos() throws TicketInvalidoException {
        assertEquals(30, new Ticket(ENTRADA, ENTRADA.plusMinutes(30).plusSeconds(59)).getMinutosEstancia());
    }

    @Test
    @DisplayName("Entrada null: mensaje y campo")
    void entradaNula() {
        FechaNulaException e = assertThrows(FechaNulaException.class, () -> new Ticket(null, ENTRADA));
        assertEquals("entrada", e.getCampo());
        assertEquals("La fecha/hora de entrada no puede ser nula", e.getMessage());
        assertInstanceOf(TicketInvalidoException.class, e);
    }

    @Test
    @DisplayName("Ambas fechas null: se informa primero de la entrada")
    void ambasNulas() {
        FechaNulaException e = assertThrows(FechaNulaException.class, () -> new Ticket(null, null));
        assertEquals("entrada", e.getCampo());
    }

    @Test
    @DisplayName("Salida anterior: la excepción guarda las dos fechas")
    void salidaAnterior() {
        LocalDateTime salida = ENTRADA.minusSeconds(1);
        SalidaAnteriorAEntradaException e = assertThrows(SalidaAnteriorAEntradaException.class,
                () -> new Ticket(ENTRADA, salida));
        assertEquals(ENTRADA, e.getEntrada());
        assertEquals(salida, e.getSalida());
        assertTrue(e.getMessage().contains("anterior a la entrada"));
    }
}
