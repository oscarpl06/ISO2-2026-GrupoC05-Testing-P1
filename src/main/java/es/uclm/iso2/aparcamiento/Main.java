package es.uclm.iso2.aparcamiento;

import es.uclm.iso2.aparcamiento.aplicacion.AplicacionAparcamiento;
import es.uclm.iso2.aparcamiento.dominio.CalculadoraTarifaAparcamiento;
import es.uclm.iso2.aparcamiento.presentacion.ConversorFechas;
import es.uclm.iso2.aparcamiento.presentacion.EscritorPantalla;
import es.uclm.iso2.aparcamiento.presentacion.LectorTeclado;

import java.time.Clock;

/**
 * Punto de entrada: solo monta las piezas y arranca la aplicación.
 */
public final class Main {

    private Main() {
    }

    /**
     * Arranca la aplicación de consola.
     *
     * @param args argumentos de línea de comandos (no se usan)
     */
    public static void main(String[] args) {
        new AplicacionAparcamiento(
                new LectorTeclado(System.in),
                new EscritorPantalla(System.out),
                new CalculadoraTarifaAparcamiento(),
                new ConversorFechas(),
                Clock.systemDefaultZone()
        ).ejecutar();
    }
}
