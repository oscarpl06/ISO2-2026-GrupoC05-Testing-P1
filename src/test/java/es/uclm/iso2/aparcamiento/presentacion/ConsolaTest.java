package es.uclm.iso2.aparcamiento.presentacion;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Pruebas de LectorTeclado y EscritorPantalla con flujos en memoria. */
@DisplayName("Consola: LectorTeclado y EscritorPantalla")
class ConsolaTest {

    private static final String NL = System.lineSeparator();

    @Test
    @DisplayName("LectorTeclado lee líneas quitando espacios y avisa del fin de entrada")
    void lectorLeeYTermina() throws FinDeEntradaException {
        LectorTeclado lector = new LectorTeclado(
                new ByteArrayInputStream("  01/12/2026 10:00  \nsalir\n".getBytes(StandardCharsets.UTF_8)));
        assertEquals("01/12/2026 10:00", lector.leerLinea());
        assertEquals("salir", lector.leerLinea());
        FinDeEntradaException e = assertThrows(FinDeEntradaException.class, lector::leerLinea);
        assertEquals("No hay más datos de entrada", e.getMessage());
    }

    @Test
    @DisplayName("LectorTeclado convierte un error de lectura en FinDeEntradaException")
    void lectorErrorDeLectura() {
        InputStream roto = new InputStream() {
            @Override
            public int read() throws IOException {
                throw new IOException("disco roto");
            }
        };
        FinDeEntradaException e = assertThrows(FinDeEntradaException.class, () -> new LectorTeclado(roto).leerLinea());
        assertInstanceOf(IOException.class, e.getCause());
        assertEquals("Error al leer los datos de entrada", e.getMessage());
    }

    @Test
    @DisplayName("EscritorPantalla escribe texto, líneas y errores")
    void escritor() {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        EscritorPantalla escritor = new EscritorPantalla(new PrintStream(bytes, true, StandardCharsets.UTF_8));
        escritor.escribir("Entrada: ");
        escritor.escribirLinea("hola");
        escritor.escribirError("algo falla");
        assertEquals("Entrada: hola" + NL + "ERROR: algo falla" + NL, bytes.toString(StandardCharsets.UTF_8));
    }
}
