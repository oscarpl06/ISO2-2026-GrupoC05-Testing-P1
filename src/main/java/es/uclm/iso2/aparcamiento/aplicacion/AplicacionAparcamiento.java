package es.uclm.iso2.aparcamiento.aplicacion;

import es.uclm.iso2.aparcamiento.dominio.CalculadoraTarifa;
import es.uclm.iso2.aparcamiento.dominio.excepciones.TicketInvalidoException;
import es.uclm.iso2.aparcamiento.presentacion.ConversorFechas;
import es.uclm.iso2.aparcamiento.presentacion.EntradaDatos;
import es.uclm.iso2.aparcamiento.presentacion.FinDeEntradaException;
import es.uclm.iso2.aparcamiento.presentacion.FormatoFechaInvalidoException;
import es.uclm.iso2.aparcamiento.presentacion.SalidaDatos;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/**
 * Bucle de la aplicación de consola: pide la entrada y la salida, calcula el coste y lo muestra.
 *
 * <p>Solo conoce abstracciones ({@link EntradaDatos}, {@link SalidaDatos},
 * {@link CalculadoraTarifa}) y recibe un {@link Clock} para obtener la hora actual,
 * de modo que puede probarse sin teclado, sin pantalla y sin depender del reloj real.</p>
 */
public class AplicacionAparcamiento {

    /** Palabra que termina la aplicación. */
    public static final String ORDEN_SALIR = "salir";

    private final EntradaDatos entrada;
    private final SalidaDatos salida;
    private final CalculadoraTarifa calculadora;
    private final ConversorFechas conversor;
    private final Clock reloj;

    /**
     * @param entrada     de dónde se leen los datos
     * @param salida      dónde se muestran los resultados
     * @param calculadora tarifa que se aplica
     * @param conversor   conversor entre texto y fecha/hora
     * @param reloj       reloj del que se obtiene la hora actual
     */
    public AplicacionAparcamiento(EntradaDatos entrada, SalidaDatos salida, CalculadoraTarifa calculadora,
                                  ConversorFechas conversor, Clock reloj) {
        this.entrada = entrada;
        this.salida = salida;
        this.calculadora = calculadora;
        this.conversor = conversor;
        this.reloj = reloj;
    }

    /**
     * Ejecuta la aplicación hasta que el usuario escribe {@value #ORDEN_SALIR} o se acaba la entrada.
     */
    public void ejecutar() {
        salida.escribirLinea("=== Calculadora de tarifas del aparcamiento ===");
        salida.escribirLinea("Formato de fecha/hora: " + ConversorFechas.PATRON_LEGIBLE
                + ". Escriba '" + ORDEN_SALIR + "' para terminar.");
        try {
            boolean continuar = true;
            while (continuar) {
                continuar = procesarTicket();
            }
        } catch (FinDeEntradaException e) {
            salida.escribirLinea("");
        }
        salida.escribirLinea("Hasta pronto.");
    }

    /**
     * Pide un ticket, calcula su coste y lo muestra.
     *
     * @return {@code false} si el usuario pidió salir; {@code true} en otro caso
     * @throws FinDeEntradaException si se acaba la entrada
     */
    boolean procesarTicket() throws FinDeEntradaException {
        salida.escribir("Fecha/hora de entrada: ");
        String textoEntrada = entrada.leerLinea();
        if (ORDEN_SALIR.equalsIgnoreCase(textoEntrada)) {
            return false;
        }
        salida.escribir("Fecha/hora de salida (vacío = ahora): ");
        String textoSalida = entrada.leerLinea();
        try {
            LocalDateTime fechaEntrada = conversor.aFecha(textoEntrada);
            LocalDateTime fechaSalida = leerSalida(textoSalida);
            BigDecimal coste = calculadora.calcularCoste(fechaEntrada, fechaSalida);
            salida.escribirLinea("Coste de la estancia: " + formatearEuros(coste));
        } catch (FormatoFechaInvalidoException | TicketInvalidoException e) {
            salida.escribirError(e.getMessage());
        }
        return true;
    }

    private LocalDateTime leerSalida(String texto) throws FormatoFechaInvalidoException {
        if (texto.isEmpty()) {
            LocalDateTime ahora = LocalDateTime.now(reloj).truncatedTo(ChronoUnit.MINUTES);
            salida.escribirLinea("Salida: " + conversor.aTexto(ahora));
            return ahora;
        }
        return conversor.aFecha(texto);
    }

    private static String formatearEuros(BigDecimal importe) {
        return String.format(Locale.forLanguageTag("es-ES"), "%.2f €", importe);
    }
}
