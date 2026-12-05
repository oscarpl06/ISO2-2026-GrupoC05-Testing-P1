package es.uclm.iso2.aparcamiento.presentacion;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("ConversorFechas")
class ConversorFechasTest {

    private final ConversorFechas conversor = new ConversorFechas();

    @Test
    @DisplayName("Convierte texto válido en fecha/hora")
    void aFechaValida() throws FormatoFechaInvalidoException {
        assertEquals(LocalDateTime.of(2024, 2, 29, 23, 50), conversor.aFecha("29/02/2024 23:50"));
    }

    @Test
    @DisplayName("Convierte fecha/hora en texto")
    void aTexto() {
        assertEquals("01/12/2026 09:05", conversor.aTexto(LocalDateTime.of(2026, 12, 1, 9, 5)));
    }

    @ParameterizedTest(name = "Rechaza \"{0}\"")
    @ValueSource(strings = {"31/02/2026 10:00", "32/12/2026 10:00", "29/02/2026 10:00", "01/12/2026 24:00",
            "2026-12-01 10:00", "01/12/2026", "", "salir"})
    void rechazaFormatosInvalidos(String texto) {
        FormatoFechaInvalidoException e = assertThrows(FormatoFechaInvalidoException.class,
                () -> conversor.aFecha(texto));
        assertEquals(texto, e.getTexto());
        assertTrue(e.getMessage().contains(ConversorFechas.PATRON_LEGIBLE));
    }
}
