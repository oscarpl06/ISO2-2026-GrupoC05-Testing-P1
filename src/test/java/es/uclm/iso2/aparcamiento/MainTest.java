package es.uclm.iso2.aparcamiento;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Comprueba que Main monta la aplicación sobre System.in / System.out. */
@DisplayName("Main")
class MainTest {

    private InputStream entradaOriginal;
    private PrintStream salidaOriginal;

    @BeforeEach
    void guardarFlujos() {
        entradaOriginal = System.in;
        salidaOriginal = System.out;
    }

    @AfterEach
    void restaurarFlujos() {
        System.setIn(entradaOriginal);
        System.setOut(salidaOriginal);
    }

    @Test
    @DisplayName("Arranca, calcula un ticket y termina con 'salir'")
    void arrancaYTermina() {
        System.setIn(new ByteArrayInputStream(
                "01/12/2026 10:00\n01/12/2026 17:10\nsalir\n".getBytes(StandardCharsets.UTF_8)));
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        System.setOut(new PrintStream(bytes, true, StandardCharsets.UTF_8));

        Main.main(new String[0]);

        String texto = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(texto.contains("Coste de la estancia: 20,00 €"));
        assertTrue(texto.contains("Hasta pronto."));
    }
}
