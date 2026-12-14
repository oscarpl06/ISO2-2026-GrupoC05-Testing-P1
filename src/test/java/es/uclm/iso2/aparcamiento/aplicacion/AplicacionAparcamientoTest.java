package es.uclm.iso2.aparcamiento.aplicacion;

import es.uclm.iso2.aparcamiento.dominio.CalculadoraTarifaAparcamiento;
import es.uclm.iso2.aparcamiento.presentacion.ConversorFechas;
import es.uclm.iso2.aparcamiento.presentacion.EntradaDatos;
import es.uclm.iso2.aparcamiento.presentacion.FinDeEntradaException;
import es.uclm.iso2.aparcamiento.presentacion.SalidaDatos;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Apartado 8.3 del paso 2: decisiones de la consola (A1, A2, A3) y sus bloques catch,
 * probadas con dobles de {@link EntradaDatos} y {@link SalidaDatos} y un {@link Clock} fijo.
 */
@DisplayName("AplicacionAparcamiento (decisiones A1-A3 de la consola)")
class AplicacionAparcamientoTest {

    private static final ZoneId ZONA = ZoneId.of("Europe/Madrid");
    /** 01/12/2026 10:31:30 en Madrid. */
    private static final Clock RELOJ = Clock.fixed(Instant.parse("2026-12-01T09:31:30Z"), ZONA);

    /** Entrada simulada: devuelve las líneas dadas y después indica fin de entrada. */
    private static final class EntradaFalsa implements EntradaDatos {
        private final Deque<String> lineas;

        EntradaFalsa(String... lineas) {
            this.lineas = new ArrayDeque<>(Arrays.asList(lineas));
        }

        @Override
        public String leerLinea() throws FinDeEntradaException {
            if (lineas.isEmpty()) {
                throw new FinDeEntradaException();
            }
            return lineas.poll();
        }
    }

    /** Salida simulada: guarda lo que se escribe. */
    private static final class SalidaFalsa implements SalidaDatos {
        final List<String> lineas = new ArrayList<>();
        final List<String> errores = new ArrayList<>();
        final StringBuilder todo = new StringBuilder();

        @Override
        public void escribir(String texto) {
            todo.append(texto);
        }

        @Override
        public void escribirLinea(String texto) {
            lineas.add(texto);
            todo.append(texto).append('\n');
        }

        @Override
        public void escribirError(String mensaje) {
            errores.add(mensaje);
            todo.append("ERROR: ").append(mensaje).append('\n');
        }
    }

    private static SalidaFalsa ejecutar(String... lineas) {
        SalidaFalsa salida = new SalidaFalsa();
        new AplicacionAparcamiento(new EntradaFalsa(lineas), salida, new CalculadoraTarifaAparcamiento(),
                new ConversorFechas(), RELOJ).ejecutar();
        return salida;
    }

    @Test
    @DisplayName("A1 = V: 'SALIR' en mayúsculas termina sin pedir la salida")
    void a1VerdaderaSalir() {
        SalidaFalsa salida = ejecutar("SALIR");
        assertFalse(salida.todo.toString().contains("Fecha/hora de salida"));
        assertEquals("Hasta pronto.", salida.lineas.get(salida.lineas.size() - 1));
        assertTrue(salida.errores.isEmpty());
    }

    @Test
    @DisplayName("A1 = F, A2 = F, A3 = V/F: un ticket válido y después salir")
    void ticketValidoYSalir() {
        SalidaFalsa salida = ejecutar("01/12/2026 10:00", "01/12/2026 10:31", "salir");
        assertTrue(salida.lineas.contains("Coste de la estancia: 0,05 €"));
        assertEquals("Hasta pronto.", salida.lineas.get(salida.lineas.size() - 1));
        assertTrue(salida.errores.isEmpty());
    }

    @Test
    @DisplayName("A3: varias vueltas del bucle con varios tickets")
    void variosTickets() {
        SalidaFalsa salida = ejecutar("01/12/2026 10:00", "01/12/2026 10:31",
                "01/12/2026 10:00", "02/12/2026 10:00", "salir");
        assertTrue(salida.lineas.contains("Coste de la estancia: 0,05 €"));
        assertTrue(salida.lineas.contains("Coste de la estancia: 20,00 €"));
    }

    @Test
    @DisplayName("A2 = V: salida vacía usa la hora del Clock (sin segundos)")
    void a2VerdaderaSalidaVacia() {
        SalidaFalsa salida = ejecutar("01/12/2026 10:00", "", "salir");
        assertTrue(salida.lineas.contains("Salida: 01/12/2026 10:31"));
        assertTrue(salida.lineas.contains("Coste de la estancia: 0,05 €"));
    }

    @Test
    @DisplayName("catch FormatoFechaInvalidoException: fecha mal escrita (32/12/2026)")
    void fechaMalEscrita() {
        SalidaFalsa salida = ejecutar("32/12/2026 10:00", "01/12/2026 10:31", "salir");
        assertEquals(1, salida.errores.size());
        assertTrue(salida.errores.get(0).contains("'32/12/2026 10:00' no es una fecha/hora válida"));
    }

    @Test
    @DisplayName("catch FormatoFechaInvalidoException: salida mal escrita")
    void salidaMalEscrita() {
        SalidaFalsa salida = ejecutar("01/12/2026 10:00", "mañana", "salir");
        assertEquals(1, salida.errores.size());
        assertTrue(salida.errores.get(0).contains("'mañana'"));
    }

    @Test
    @DisplayName("catch TicketInvalidoException: salida anterior a la entrada")
    void salidaAnterior() {
        SalidaFalsa salida = ejecutar("01/12/2026 10:00", "01/12/2026 09:00", "salir");
        assertEquals(1, salida.errores.size());
        assertTrue(salida.errores.get(0).contains("anterior a la entrada"));
    }

    @Test
    @DisplayName("catch FinDeEntradaException: se acaba la entrada sin escribir 'salir'")
    void finDeEntrada() {
        SalidaFalsa salida = ejecutar("01/12/2026 10:00");
        int n = salida.lineas.size();
        assertEquals("", salida.lineas.get(n - 2));
        assertEquals("Hasta pronto.", salida.lineas.get(n - 1));
    }

    @Test
    @DisplayName("Muestra la cabecera con el formato de fecha")
    void cabecera() {
        SalidaFalsa salida = ejecutar("salir");
        assertEquals("=== Calculadora de tarifas del aparcamiento ===", salida.lineas.get(0));
        assertTrue(salida.lineas.get(1).contains(ConversorFechas.PATRON_LEGIBLE));
    }
}
