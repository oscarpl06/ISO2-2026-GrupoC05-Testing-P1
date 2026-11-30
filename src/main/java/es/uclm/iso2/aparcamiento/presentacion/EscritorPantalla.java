package es.uclm.iso2.aparcamiento.presentacion;

import java.io.PrintStream;

/**
 * Escribe los mensajes en un flujo de salida (normalmente la pantalla, {@code System.out}).
 */
public class EscritorPantalla implements SalidaDatos {

    private final PrintStream salida;

    /**
     * @param salida flujo en el que se escriben los mensajes
     */
    public EscritorPantalla(PrintStream salida) {
        this.salida = salida;
    }

    @Override
    public void escribir(String texto) {
        salida.print(texto);
        salida.flush();
    }

    @Override
    public void escribirLinea(String texto) {
        salida.println(texto);
    }

    @Override
    public void escribirError(String mensaje) {
        salida.println("ERROR: " + mensaje);
    }
}
